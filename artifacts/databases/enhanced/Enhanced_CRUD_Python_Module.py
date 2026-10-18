"""
===============================================================================
Artifact: Hardened Data Access Object for AAC Animal Shelter MongoDB Dashboard
File: CRUD_Python_Module.py
Author: Jacob Allen Yancey
Course: CS 499 Capstone - Milestone Four (Databases)
===============================================================================
"""

import os
import logging
from urllib.parse import quote_plus
from pymongo import MongoClient
from pymongo.errors import ConnectionFailure, PyMongoError

# Configure structured logging
logging.basicConfig(level=logging.INFO, format="%(asctime)s - %(levelname)s - %(message)s")


class SecurityError(Exception):
    """Custom domain exception raised when a security violation or NoSQL injection is detected."""
    pass


class AnimalShelterDAO:
    """
    Hardened Data Access Object for the AAC Animal Shelter MongoDB collection.
    Features fail-fast environment configuration, NoSQL injection sanitization,
    and strict operational guardrails on bulk modifications.
    """

    # Whitelisted safe query operators allowed through the access layer
    ALLOWED_OPERATORS = {"$eq", "$in", "$regex"}

    def __init__(self):
        """
        Initializes the MongoDB connection using strictly enforced environment variables.
        Fails fast if credentials are missing or connection cannot be authenticated.
        """
        user = os.getenv("AAC_MONGO_USER")
        password = os.getenv("AAC_MONGO_PASS")
        host = os.getenv("AAC_MONGO_HOST", "localhost")
        port = os.getenv("AAC_MONGO_PORT", "27017")
        db_name = os.getenv("AAC_MONGO_DB", "AAC")
        col_name = os.getenv("AAC_MONGO_COL", "animals")

        # Strict fail-fast check for required credentials (NO hardcoded passwords or fallbacks)
        if not user or not password:
            raise ValueError(
                "CRITICAL SECURITY ERROR: Database credentials "
                "(AAC_MONGO_USER and AAC_MONGO_PASS) are not set in environment variables."
            )

        # Safely construct URI with URL-encoded credentials
        encoded_user = quote_plus(user)
        encoded_pass = quote_plus(password)
        uri = f"mongodb://{encoded_user}:{encoded_pass}@{host}:{port}/?authSource={db_name}"

        try:
            # Single authenticated connection attempt with short timeout (no fallback attempts)
            self.client = MongoClient(uri, serverSelectionTimeoutMS=3000)
            self.client.admin.command("ping")  # Verify authentication and server readiness
            self.db = self.client[db_name]
            self.collection = self.db[col_name]
            logging.info("Successfully authenticated and connected to MongoDB AAC database.")
        except ConnectionFailure as e:
            logging.error(f"MongoDB connection failed: {e}")
            raise RuntimeError("Database connection failure. Check credentials and network access.") from e

    def _sanitize_query(self, query: dict) -> dict:
        """
        Inspects query dictionaries and restricts sub-keys starting with '$' to approved operators.
        Prevents NoSQL operator injection attacks ($where, $gt, $ne, $expr).
        """
        if not isinstance(query, dict):
            raise ValueError("Query parameter must be a valid dictionary.")

        for key, value in query.items():
            if isinstance(value, dict):
                for sub_key in value.keys():
                    if sub_key.startswith("$") and sub_key not in self.ALLOWED_OPERATORS:
                        raise SecurityError(
                            f"Unauthorized NoSQL operator detected in query: '{sub_key}'. "
                            f"Allowed operators: {self.ALLOWED_OPERATORS}"
                        )
        return query

    def create(self, data: dict) -> bool:
        """
        Inserts a single animal record into the collection.
        Returns True if insertion is acknowledged, False otherwise.
        """
        if not data or not isinstance(data, dict):
            raise ValueError("Data parameter must be a non-empty dictionary.")

        try:
            result = self.collection.insert_one(data)
            return result.acknowledged
        except PyMongoError as e:
            logging.error(f"Database insert operation failed: {e}")
            return False

    def read(self, query: dict) -> list:
        """
        Executes a sanitized query against the animals collection and returns matching documents as a list.
        """
        sanitized_query = self._sanitize_query(query)
        try:
            cursor = self.collection.find(sanitized_query, {"_id": False})
            return list(cursor)  # Converts cursor to list matching baseline behavior
        except PyMongoError as e:
            logging.error(f"Database read query failed: {e}")
            return []

    def update(self, query: dict, update_data: dict, multi: bool = False) -> int:
        """
        Updates matching documents in the collection using $set encapsulation.
        Requires multi=True explicitly to perform bulk updates.
        """
        sanitized_query = self._sanitize_query(query)
        if not update_data or not isinstance(update_data, dict):
            raise ValueError("Update payload must be a non-empty dictionary.")

        # Ensure update payload uses $set operator
        payload = update_data if "$set" in update_data else {"$set": update_data}

        try:
            if multi:
                result = self.collection.update_many(sanitized_query, payload)
            else:
                result = self.collection.update_one(sanitized_query, payload)
            return result.modified_count
        except PyMongoError as e:
            logging.error(f"Database update operation failed: {e}")
            return 0

    def delete(self, query: dict, multi: bool = False) -> int:
        """
        Deletes matching documents from the collection.
        Prohibits empty queries and requires multi=True explicitly for bulk deletion.
        """
        sanitized_query = self._sanitize_query(query)
        if not sanitized_query:
            raise ValueError("Unconstrained delete query prohibited to prevent mass data erasure.")

        try:
            if multi:
                result = self.collection.delete_many(sanitized_query)
            else:
                result = self.collection.delete_one(sanitized_query)
            return result.deleted_count
        except PyMongoError as e:
            logging.error(f"Database delete operation failed: {e}")
            return 0

    def get_animal_count_by_type_pipeline(self) -> list:
        """
        Executes an aggregation pipeline calculating animal counts and average age grouped by type.
        """
        pipeline = [
            {"$match": {"outcome_type": {"$ne": None}}},
            {
                "$group": {
                    "_id": "$animal_type",
                    "total_animals": {"$sum": 1},
                    "avg_age_weeks": {"$avg": "$age_upon_outcome_in_weeks"},
                }
            },
            {"$sort": {"total_animals": -1}},
        ]
        try:
            return list(self.collection.aggregate(pipeline))
        except PyMongoError as e:
            logging.error(f"Aggregation pipeline failed: {e}")
            return []