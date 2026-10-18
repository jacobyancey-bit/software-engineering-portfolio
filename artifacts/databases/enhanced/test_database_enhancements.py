"""
===============================================================================
Artifact: Verification, Index Profiling & Security Test Suite
File: test_database_enhancements.py
Author: Jacob Allen Yancey
===============================================================================
"""

import os
import unittest
from crudmodule import AnimalShelter, SecurityError


class TestDatabaseEnhancements(unittest.TestCase):

    @classmethod
    def setUpClass(cls):
        """Sets up environment variables and establishes the DAO instance for testing."""
        os.environ["AAC_MONGO_USER"] = "aacuser"
        os.environ["AAC_MONGO_PASS"] = "aacpassword"
        os.environ["AAC_MONGO_HOST"] = "localhost"
        os.environ["AAC_MONGO_PORT"] = "27017"
        os.environ["AAC_MONGO_DB"] = "aac"
        os.environ["AAC_MONGO_COL"] = "animals"

        cls.dao = AnimalShelter()

        # Create compound index to optimize high-frequency dashboard searches
        cls.dao.collection.create_index(
            [("animal_type", 1), ("breed", 1)],
            name="idx_animal_type_breed"
        )

    def test_01_index_utilization_explain_plan(self):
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

    def test_02_nosql_injection_sanitization_blocking(self):
        """
        Verifies that unapproved NoSQL operators ($gt, $where, $ne) are caught by
        _sanitize_query and trigger a SecurityError.
        """
        malicious_query = {"age_upon_outcome_in_weeks": {"$gt": 52}}

        with self.assertRaises(SecurityError) as context:
            self.dao.read(malicious_query)

        print(f"[Security Test] Successfully caught injection: {context.exception}")

    def test_03_fail_fast_missing_credentials(self):
        """
        Verifies that initializing the DAO without environment credentials
        fails fast with a ValueError.
        """
        saved_pass = os.environ.pop("AAC_MONGO_PASS", None)
        try:
            with self.assertRaises(ValueError):
                AnimalShelter()
            print("[Fail-Fast Test] Missing credential correctly rejected.")
        finally:
            if saved_pass:
                os.environ["AAC_MONGO_PASS"] = saved_pass

    def test_04_unconstrained_delete_prevention(self):
        """
        Verifies that empty queries passed to delete() are blocked.
        """
        with self.assertRaises(ValueError):
            self.dao.delete({})
        print("[Operational Guardrail Test] Unconstrained delete attempt correctly blocked.")


if __name__ == "__main__":
    unittest.main()