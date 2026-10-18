#ifndef COURSE_GRAPH_H
#define COURSE_GRAPH_H

#include <iostream>
#include <vector>
#include <string>
#include <unordered_map>
#include <queue>
#include <algorithm>

struct TopologicalResult {
    std::vector<std::string> recommendedSequence;
    bool hasCycle;
    std::vector<std::string> cyclicCourses;
    bool isUniqueSchedule; // Notes if multiple valid orderings exist
};

class CourseGraph {
private:
    std::unordered_map<std::string, std::vector<std::string>> adjList;
    std::unordered_map<std::string, int> inDegree;

public:
    void addCourse(const std::string& courseId) {
        if (inDegree.find(courseId) == inDegree.end()) {
            inDegree[courseId] = 0;
            adjList[courseId] = {};
        }
    }

    void addPrerequisite(const std::string& prereq, const std::string& target) {
        addCourse(prereq);
        addCourse(target);
        adjList[prereq].push_back(target);
        inDegree[target]++;
    }

    // Kahn's Algorithm for Topological Sort
    // Correctly detects cycles (without eliminating them) and evaluates schedule uniqueness
    TopologicalResult getRecommendedSequence() const {
        TopologicalResult result;
        result.hasCycle = false;
        result.isUniqueSchedule = true;

        std::unordered_map<std::string, int> tempInDegree = inDegree;
        std::queue<std::string> zeroDegreeQueue;

        for (const auto& pair : tempInDegree) {
            if (pair.second == 0) {
                zeroDegreeQueue.push(pair.first);
            }
        }

        while (!zeroDegreeQueue.empty()) {
            // If more than 1 node has in-degree 0 at the same time, ordering is non-unique
            if (zeroDegreeQueue.size() > 1) {
                result.isUniqueSchedule = false;
            }

            std::string current = zeroDegreeQueue.front();
            zeroDegreeQueue.pop();
            result.recommendedSequence.push_back(current);

            for (const std::string& neighbor : adjList.at(current)) {
                tempInDegree[neighbor]--;
                if (tempInDegree[neighbor] == 0) {
                    zeroDegreeQueue.push(neighbor);
                }
            }
        }

        // Cycle Detection Check: If sorted output size != total vertices, cycles exist
        if (result.recommendedSequence.size() != inDegree.size()) {
            result.hasCycle = true;
            for (const auto& pair : tempInDegree) {
                if (pair.second > 0) {
                    result.cyclicCourses.push_back(pair.first);
                }
            }
        }

        return result;
    }
};

#endif // COURSE_GRAPH_H