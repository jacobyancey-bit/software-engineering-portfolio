"""
===============================================================================
Artifact: Verification, Index Profiling & Security Test Suite
File: test_database_enhancements.py
Author: Jacob Allen Yancey
Course: CS 499 Capstone - Milestone Four (Databases)

Remediates instructor feedback (5-1 Journal, 5-2 Milestone Four, 6-1 Journal):
  1. Import mismatch fixed: imports from 'Enhanced_CRUD_Python_Module', class AnimalShelterDAO.
  2. Sanitization tests are mock-isolated — no live MongoDB required to test security logic.
  3. Top-level operator injection tests added (e.g., {"$where": "..."}).
  4. Recursively nested operator tests added (e.g., {"$or": [{"age": {"$gt": 5}}]}).
  5. Empty update filter rejection test added.
  6. Live connection tests (index profiling) remain for environments with MongoDB available.
===============================================================================
"""

import os
import unittest
from unittest.mock import MagicMock, patch
from Enhanced_CRUD_Python_Module import AnimalShelterDAO, AnimalShelter, SecurityError


# =============================================================================
# GROUP 1: Security & Validation Tests (MOCK-ISOLATED — No MongoDB Required)
# Tests that verify _sanitize_query(), fail-fast config, and empty filter guards
# without requiring an active database connection.
# =============================================================================

class TestSecurityAndValidation(unittest.TestCase):
    """
    Fully mock-isolated security test suite.
    Tests sanitization, fail-fast credential rejection, and empty filter guards.
    No live MongoDB connection is required for this test group.
    """

    def setUp(self):
        """
        Creates an AnimalShelterDAO instance with all MongoDB internals mocked out.
        This isolates security logic from infrastructure availability.
        """
        with patch("Enhanced_CRUD_Python_Module.MongoClient") as mock_client_cls:
            mock_client = MagicMock()
            mock_client_cls.return_value = mock_client
            mock_client.admin.command.return_value = {"ok": 1}
            mock_client.__getitem__.return_value = MagicMock()

            os.environ["AAC_MONGO_USER"] = "testuser"
            os.environ["AAC_MONGO_PASS"] = "testpass"

            self.dao = AnimalShelterDAO()
            # Mock the collection so no DB calls are made
            self.dao.collection = MagicMock()

    # -------------------------------------------------------------------------
    # FAIL-FAST CREDENTIAL TESTS
    # -------------------------------------------------------------------------

    def test_01_fail_fast_missing_user(self):
        """
        Verifies that initializing AnimalShelterDAO without AAC_MONGO_USER
        raises ValueError immediately (fail-fast, no fallback).
        """
        saved_user = os.environ.pop("AAC_MONGO_USER", None)
        try:
            with self.assertRaises(ValueError) as ctx:
                AnimalShelterDAO()
            self.assertIn("credentials", str(ctx.exception).lower())
            print("[PASS] Fail-Fast: Missing user credential correctly rejected.")
        finally:
            if saved_user:
                os.environ["AAC_MONGO_USER"] = saved_user

    def test_02_fail_fast_missing_password(self):
        """
        Verifies that initializing AnimalShelterDAO without AAC_MONGO_PASS
        raises ValueError immediately.
        """
        saved_pass = os.environ.pop("AAC_MONGO_PASS", None)
        try:
            with self.assertRaises(ValueError):
                AnimalShelterDAO()
            print("[PASS] Fail-Fast: Missing password credential correctly rejected.")
        finally:
            if saved_pass:
                os.environ["AAC_MONGO_PASS"] = saved_pass

    # -------------------------------------------------------------------------
    # NOSQL INJECTION SANITIZATION TESTS
    # -------------------------------------------------------------------------

    def test_03_sanitizer_blocks_nested_operator(self):
        """
        Verifies that classic nested-value injection ($gt inside a field value)
        is caught by _sanitize_query and raises SecurityError.
        """
        malicious_query = {"age_upon_outcome_in_weeks": {"$gt": 52}}
        with self.assertRaises(SecurityError) as ctx:
            self.dao._sanitize_query(malicious_query)
        self.assertIn("$gt", str(ctx.exception))
        print(f"[PASS] Sanitizer blocked nested operator: {ctx.exception}")

    def test_04_sanitizer_blocks_top_level_operator(self):
        """
        Verifies that top-level operator injection (e.g., $where) is caught.
        Remediates 5-1/6-1 feedback: 'sanitizer misses top-level operators'.
        """
        malicious_query = {"$where": "sleep(5000)"}
        with self.assertRaises(SecurityError) as ctx:
            self.dao._sanitize_query(malicious_query)
        self.assertIn("$where", str(ctx.exception))
        print(f"[PASS] Sanitizer blocked top-level operator: {ctx.exception}")

    def test_05_sanitizer_blocks_deeply_nested_operator(self):
        """
        Verifies that operators nested inside list-valued keys ($or/$and pattern)
        are caught recursively.
        Remediates 5-1/6-1 feedback: 'sanitizer misses deeper nested operators'.
        """
        malicious_query = {"$or": [{"age_upon_outcome_in_weeks": {"$gt": 5}}]}
        with self.assertRaises(SecurityError) as ctx:
            self.dao._sanitize_query(malicious_query)
        print(f"[PASS] Sanitizer blocked deeply nested operator: {ctx.exception}")

    def test_06_sanitizer_blocks_ne_operator(self):
        """
        Verifies that $ne (not equal) — a common injection vector — is blocked.
        """
        malicious_query = {"animal_type": {"$ne": "Dog"}}
        with self.assertRaises(SecurityError) as ctx:
            self.dao._sanitize_query(malicious_query)
        self.assertIn("$ne", str(ctx.exception))
        print(f"[PASS] Sanitizer blocked $ne operator: {ctx.exception}")

    def test_07_sanitizer_allows_whitelisted_operators(self):
        """
        Verifies that whitelisted operators ($eq, $in, $regex) pass through without error.
        """
        safe_query = {
            "animal_type": {"$eq": "Dog"},
            "breed": {"$in": ["Labrador Retriever", "Beagle"]},
            "name": {"$regex": "^Max"}
        }
        result = self.dao._sanitize_query(safe_query)
        self.assertEqual(result, safe_query)
        print("[PASS] Sanitizer correctly passed whitelisted operators through.")

    # -------------------------------------------------------------------------
    # EMPTY FILTER GUARD TESTS
    # -------------------------------------------------------------------------

    def test_08_empty_update_filter_rejected(self):
        """
        Verifies that an empty query dict passed to update() raises ValueError.
        Remediates 5-1/6-1 feedback: 'empty update filters remain possible'.
        """
        with self.assertRaises(ValueError) as ctx:
            self.dao.update({}, {"name": "Updated"})
        self.assertIn("mass data corruption", str(ctx.exception))
        print(f"[PASS] Empty update filter correctly rejected: {ctx.exception}")

    def test_09_empty_delete_filter_rejected(self):
        """
        Verifies that an empty query dict passed to delete() raises ValueError.
        """
        with self.assertRaises(ValueError) as ctx:
            self.dao.delete({})
        print(f"[PASS] Empty delete filter correctly rejected: {ctx.exception}")

    def test_10_alias_compatibility(self):
        """
        Verifies that the AnimalShelter alias resolves to AnimalShelterDAO
        for backwards compatibility with earlier test file imports.
        """
        self.assertIs(AnimalShelter, AnimalShelterDAO)
        print("[PASS] AnimalShelter alias correctly resolves to AnimalShelterDAO.")


# =============================================================================
# GROUP 2: Live Connection Tests (Require MongoDB on localhost:27017)
# These tests verify compound index utilization via .explain("executionStats").
# They are skipped gracefully if no live database is available.
# =============================================================================

class TestLiveIndexProfiling(unittest.TestCase):
    """
    Live database integration tests for index profiling.
    Requires a MongoDB instance running on localhost:27017 with the AAC database.
    Tests are skipped gracefully if the connection cannot be established.
    """

    @classmethod
    def setUpClass(cls):
        """Attempts live connection; marks class as skipped if unavailable."""
        cls.dao = None
        try:
            os.environ["AAC_MONGO_USER"] = "aacuser"
            os.environ["AAC_MONGO_PASS"] = "aacpassword"
            os.environ["AAC_MONGO_HOST"] = "localhost"
            os.environ["AAC_MONGO_PORT"] = "27017"
            os.environ["AAC_MONGO_DB"] = "aac"
            os.environ["AAC_MONGO_COL"] = "animals"

            cls.dao = AnimalShelterDAO()

            # Create compound index to optimize high-frequency dashboard searches
            cls.dao.collection.create_index(
                [("animal_type", 1), ("breed", 1)],
                name="idx_animal_type_breed"
            )
            print("\n[Live Tests] MongoDB connection established. Running live profiling tests.")
        except Exception as e:
            print(f"\n[Live Tests] Skipping: MongoDB unavailable ({e})")

    def setUp(self):
        if self.dao is None:
            self.skipTest("MongoDB not available")

    def test_live_01_index_utilization_explain_plan(self):
        """
        Verifies that high-frequency queries utilize the compound index (IXSCAN)
        rather than performing a full collection scan (COLLSCAN).
        """
        query = {"animal_type": "Dog", "breed": "Labrador Retriever"}
        explain_plan = self.dao.collection.find(query).explain("executionStats")

        winning_plan = explain_plan["queryPlanner"]["winningPlan"]

        # Resolve stage from root or nested inputStage
        stage = winning_plan.get("stage")
        if stage == "FETCH":
            stage = winning_plan.get("inputStage", {}).get("stage")

        print(f"\n[Index Profiling Test] Query Plan Execution Stage: {stage}")
        self.assertEqual(
            stage, "IXSCAN",
            f"Expected index scan (IXSCAN), but query executed with stage: {stage}"
        )


if __name__ == "__main__":
    unittest.main(verbosity=2)