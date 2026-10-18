"""
===============================================================================
Artifact: Hardened Data Access Object for AAC Animal Shelter MongoDB Dashboard
Module: Enhanced_CRUD_Python_Module.py
Author: Jacob Allen Yancey
Course: CS 499 Computer Science Capstone (Databases Enhancement)

Architectural Overview:
  - Fail-Fast Environment Configuration: Enforces credential retrieval via
    system environment variables (AAC_MONGO_USER, AAC_MONGO_PASS) with zero fallback
    passwords or silent unauthenticated attempts.
  - Defense-in-Depth Query Sanitization: Recursive tree-walker (_check_operators_recursive)
    inspects queries across all nesting depths (top-level keys, nested sub-documents,
    and logical operator lists), restricting '$' operators to an approved whitelist.
  - Operational Guardrails: Explicit multi=True flags required for bulk operations;
    unconstrained empty query filters ({}) are strictly rejected across both update()
    and delete() routines to prevent collection-wide data corruption.
  - Data Aggregation: Multi-stage pipeline computing demographic metrics and averages.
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
    Features fail-fast environment configuration, recursive NoSQL injection sanitization,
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
        Recursively inspects query dictionaries and restricts any key starting with '$'
        to the ALLOWED_OPERATORS whitelist.

        Protects against NoSQL operator injection across all nesting depths:
          - Top-level operator keys:    {"$where": "..."} -> SecurityError
          - Nested dictionary values:   {"age": {"$gt": 5}} -> SecurityError
          - List-wrapped expressions:   {"$or": [{"age": {"$gt": 5}}]} -> SecurityError
        """
        if not isinstance(query, dict):
            raise ValueError("Query parameter must be a valid dictionary.")

        self._check_operators_recursive(query)
        return query

    def _check_operators_recursive(self, obj):
        """
        Walks any nested dict or list structure and raises SecurityError
        on any disallowed '$' operator at any depth.
        """
        if isinstance(obj, dict):
            for key, value in obj.items():
                # Check the key itself (catches top-level operators like $where, $expr)
                if key.startswith("$") and key not in self.ALLOWED_OPERATORS:
                    raise SecurityError(
                        f"Unauthorized NoSQL operator detected: '{key}'. "
                        f"Allowed operators: {self.ALLOWED_OPERATORS}"
                    )
                # Recurse into the value (catches nested and list-wrapped operators)
                self._check_operators_recursive(value)
        elif isinstance(obj, list):
            for item in obj:
                self._check_operators_recursive(item)
        # Scalar values (str, int, bool, None) are safe — no action needed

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
        Rejects empty query filters ({}) to prevent unconstrained mass data corruption.
        """
        # Reject empty query filters to prevent unconstrained mass update
        if not query:
            raise ValueError("Unconstrained update query prohibited to prevent mass data corruption.")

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


# Backwards-compatible alias so test files importing 'AnimalShelter' continue to work
AnimalShelter = AnimalShelterDAO