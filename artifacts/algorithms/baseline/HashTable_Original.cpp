// HashTable.cpp : Original CS 300 Linear Search Baseline Program
//

#include "Course.h"
#include <iostream>
#include <vector>
#include <fstream>
#include <sstream>
#include <algorithm>

// Original linear search baseline O(N) lookup
Course* searchCourseLinear(std::vector<Course>& catalog, const std::string& courseId) {
    for (auto& course : catalog) {
        if (course.courseId == courseId) {
            return &course;
        }
    }
    return nullptr; // Return null if course is not found
}

// Display course details and prerequisites
void printCourseInformation(const Course& course) {
    std::cout << course.courseId << ", " << course.title << std::endl;
    std::cout << "Prerequisites: ";
    if (course.prerequisites.empty()) {
        std::cout << "None" << std::endl;
    }
    else {
        for (size_t i = 0; i < course.prerequisites.size(); ++i) {
            std::cout << course.prerequisites[i];
            if (i < course.prerequisites.size() - 1) {
                std::cout << ", ";
            }
        }
        std::cout << std::endl;
    }
}

// Load courses from CSV file into std::vector<Course>
bool loadCourseData(const std::string& csvPath, std::vector<Course>& catalog) {
    std::ifstream file(csvPath);
    if (!file.is_open()) {
        return false;
    }

    std::string line;
    while (std::getline(file, line)) {
        if (line.empty()) continue;

        std::stringstream ss(line);
        std::string token;
        std::vector<std::string> tokens;

        while (std::getline(ss, token, ',')) {
            // Trim potential whitespace or carriage returns
            token.erase(0, token.find_first_not_of(" \t\r\n"));
            token.erase(token.find_last_not_of(" \t\r\n") + 1);
            if (!token.empty()) {
                tokens.push_back(token);
            }
        }

        if (tokens.size() >= 2) {
            std::string id = tokens[0];
            std::string title = tokens[1];
            std::vector<std::string> prereqs;
            for (size_t i = 2; i < tokens.size(); ++i) {
                prereqs.push_back(tokens[i]);
            }
            catalog.push_back(Course(id, title, prereqs));
        }
    }

    file.close();
    std::cout << "Successfully loaded " << catalog.size() << " courses into std::vector from " << csvPath << std::endl;
    return true;
}

int main() {
    std::vector<Course> courseCatalog;

    std::cout << "=== CS 300 ORIGINAL COURSE ADVISING SYSTEM (VECTOR BASELINE) ===" << std::endl;

    // Multi-path resilient CSV file search
    std::vector<std::string> searchPaths = {
        "CS300_ABC_Course_Sys_Input.csv",
        "../CS300_ABC_Course_Sys_Input.csv",
        "../../CS300_ABC_Course_Sys_Input.csv",
        "HashTable_Original/CS300_ABC_Course_Sys_Input.csv"
    };

    bool loadedSuccessfully = false;
    for (const auto& path : searchPaths) {
        if (loadCourseData(path, courseCatalog)) {
            loadedSuccessfully = true;
            break;
        }
    }

    if (!loadedSuccessfully) {
        std::cout << "Unable to locate CS300_ABC_Course_Sys_Input.csv in relative paths." << std::endl;
        std::cout << "Populating sample fallback data for testing..." << std::endl;
        courseCatalog.push_back(Course("MATH201", "Discrete Mathematics", {}));
        courseCatalog.push_back(Course("CS100", "Introduction to Computer Science", {}));
        courseCatalog.push_back(Course("CS200", "Data Structures", { "CS100", "MATH201" }));
        courseCatalog.push_back(Course("CS300", "Algorithms", { "CS200" }));
    }

    // Demonstrate baseline linear search O(N)
    std::string searchKey = "CS300";
    std::cout << "\nSearching for course: " << searchKey << " using linear vector search..." << std::endl;

    Course* result = searchCourseLinear(courseCatalog, searchKey);
    if (result != nullptr) {
        std::cout << "Course Found:" << std::endl;
        printCourseInformation(*result);
    }
    else {
        std::cout << "Course " << searchKey << " not found." << std::endl;
    }

    return 0;
}