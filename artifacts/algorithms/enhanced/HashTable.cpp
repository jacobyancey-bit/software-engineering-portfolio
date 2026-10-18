// HashTable.cpp : Driver program for CS 499 Milestone Three Algorithms & Data Structures Enhancement
//

#include "Course.h"
#include "EnhancedHashTable.h"
#include "CourseGraph.h"
#include <iostream>
#include <vector>
#include <unordered_map>
#include <chrono>
#include <cassert>
#include <iomanip>

// Helper Linear Search for vector comparison
Course* linearSearchVector(std::vector<Course>& catalog, const std::string& targetId) {
    for (auto& course : catalog) {
        if (course.courseId == targetId) return &course;
    }
    return nullptr;
}

// 1. BENCHMARK SUITE: std::vector vs Custom DJB2 Hash Table vs std::unordered_map
void runBenchmarkSuite() {
    std::cout << "====================================================\n";
    std::cout << "  BENCHMARK: Custom DJB2 vs std::unordered_map vs Vector\n";
    std::cout << "====================================================\n";

    const int numRecords = 5000;
    std::vector<Course> vectorCatalog;
    EnhancedHashTable customHashTable(101, 0.75f);
    std::unordered_map<std::string, Course> stlMap;

    // Populate Datasets
    for (int i = 0; i < numRecords; ++i) {
        std::string id = "CS" + std::to_string(100 + i);
        Course c(id, "Course Title " + std::to_string(i), {});
        vectorCatalog.push_back(c);
        customHashTable.insert(c);
        stlMap[id] = c;
    }

    std::string targetId = "CS" + std::to_string(100 + numRecords - 1); // Worst case for vector

    // Benchmark std::vector
    auto start = std::chrono::high_resolution_clock::now();
    Course* res1 = linearSearchVector(vectorCatalog, targetId);
    auto end = std::chrono::high_resolution_clock::now();
    double vectorTime = std::chrono::duration<double, std::milli>(end - start).count();

    // Verify result is valid (also prevents unused-variable warnings)
    assert(res1 != nullptr && res1->courseId == targetId);

    // Benchmark Custom DJB2 Hash Table
    start = std::chrono::high_resolution_clock::now();
    Course* res2 = customHashTable.search(targetId);
    end = std::chrono::high_resolution_clock::now();
    double customHashTime = std::chrono::duration<double, std::milli>(end - start).count();

    assert(res2 != nullptr && res2->courseId == targetId);

    // Benchmark std::unordered_map
    start = std::chrono::high_resolution_clock::now();
    auto it = stlMap.find(targetId);
    end = std::chrono::high_resolution_clock::now();
    double stlMapTime = std::chrono::duration<double, std::milli>(end - start).count();

    assert(it != stlMap.end() && it->first == targetId);

    std::cout << std::fixed << std::setprecision(5);
    std::cout << "Vector O(N) Lookup Time        : " << vectorTime << " ms\n";
    std::cout << "Custom DJB2 O(1) Lookup Time   : " << customHashTime << " ms\n";
    std::cout << "std::unordered_map Lookup Time : " << stlMapTime << " ms\n";
    std::cout << "Custom Table Final Load Factor  : " << customHashTable.currentLoadFactor() << "\n";
    std::cout << "Custom Table Bucket Count       : " << customHashTable.bucketCount() << "\n\n";
}

// 2. EDGE-CASE & UNIT TEST SUITE
void runEdgeCaseTests() {
    std::cout << "====================================================\n";
    std::cout << "  RUNNING EDGE-CASE & RIGOROUS UNIT TESTS\n";
    std::cout << "====================================================\n";

    // Test A: Collision & Dynamic Rehashing Verification
    EnhancedHashTable testTable(3, 0.75f); // Force small initial capacity
    testTable.insert(Course("CS101", "Intro to CS", {}));
    testTable.insert(Course("CS102", "Data Structures", {}));
    testTable.insert(Course("CS201", "Algorithms", {})); // Triggers rehash at alpha > 0.75

    assert(testTable.bucketCount() > 3);
    std::cout << "[PASS] Dynamic Rehashing & Load Factor Threshold Test\n";

    // Test B: Missing-Course Lookup Handling
    Course* missingResult = testTable.search("NON_EXISTENT_999");
    assert(missingResult == nullptr);
    std::cout << "[PASS] Missing-Course Safe Retrieval Test\n";

    // Test C: Cycle Detection in Prerequisite Graph
    CourseGraph cyclicGraph;
    cyclicGraph.addPrerequisite("CS100", "CS200");
    cyclicGraph.addPrerequisite("CS200", "CS300");
    cyclicGraph.addPrerequisite("CS300", "CS100"); // Circular dependency loop

    TopologicalResult cycleRes = cyclicGraph.getRecommendedSequence();
    assert(cycleRes.hasCycle == true);
    assert(cycleRes.cyclicCourses.size() > 0);
    std::cout << "[PASS] Cycle Detection & Deadlock Reporting Test\n";

    // Test D: Schedule Non-Uniqueness Evaluation
    CourseGraph branchingGraph;
    branchingGraph.addPrerequisite("MATH101", "CS200");
    branchingGraph.addPrerequisite("CS101", "CS200"); // Parallel prerequisites

    TopologicalResult branchRes = branchingGraph.getRecommendedSequence();
    assert(branchRes.hasCycle == false);
    assert(branchRes.isUniqueSchedule == false);
    std::cout << "[PASS] Schedule Non-Uniqueness Evaluation Test\n\n";
}

int main() {
    runBenchmarkSuite();
    runEdgeCaseTests();
    std::cout << "All benchmark metrics and test cases executed successfully!\n";
    return 0;
}