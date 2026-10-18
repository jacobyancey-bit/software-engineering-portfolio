#ifndef ENHANCED_HASH_TABLE_H
#define ENHANCED_HASH_TABLE_H

#include "Course.h"
#include <iostream>
#include <vector>
#include <string>
#include <chrono>
#include <unordered_map>
#include <iomanip>

class EnhancedHashTable {
private:
    struct Node {
        Course course;
        Node* next;
        Node(const Course& c) : course(c), next(nullptr) {}
    };

    std::vector<Node*> buckets;
    size_t tableSize;
    size_t numElements;
    float maxLoadFactor;
    size_t collisionCount;

    // DJB2 String Hashing Algorithm
    unsigned long djb2Hash(const std::string& str) const {
        unsigned long hash = 5381;
        for (char c : str) {
            hash = ((hash << 5) + hash) + c; // hash * 33 + c
        }
        return hash;
    }

    void rehash(size_t newSize) {
        std::vector<Node*> newBuckets(newSize, nullptr);
        for (size_t i = 0; i < tableSize; ++i) {
            Node* current = buckets[i];
            while (current != nullptr) {
                Node* nextNode = current->next;
                unsigned long newIdx = djb2Hash(current->course.courseId) % newSize;

                current->next = newBuckets[newIdx];
                newBuckets[newIdx] = current;

                current = nextNode;
            }
        }
        buckets = std::move(newBuckets);
        tableSize = newSize;
    }

public:
    explicit EnhancedHashTable(size_t initialSize = 7, float loadFactorThreshold = 0.75f)
        : tableSize(initialSize), numElements(0), maxLoadFactor(loadFactorThreshold), collisionCount(0) {
        buckets.resize(tableSize, nullptr);
    }

    ~EnhancedHashTable() {
        for (size_t i = 0; i < tableSize; ++i) {
            Node* current = buckets[i];
            while (current != nullptr) {
                Node* temp = current;
                current = current->next;
                delete temp;
            }
        }
    }

    void insert(const Course& course) {
        if (static_cast<float>(numElements + 1) / tableSize > maxLoadFactor) {
            rehash(tableSize * 2 + 1);
        }

        unsigned long index = djb2Hash(course.courseId) % tableSize;
        Node* current = buckets[index];

        if (current != nullptr) {
            collisionCount++; // Tracking collision metrics for analysis
        }

        while (current != nullptr) {
            if (current->course.courseId == course.courseId) {
                current->course = course; // Key update
                return;
            }
            current = current->next;
        }

        Node* newNode = new Node(course);
        newNode->next = buckets[index];
        buckets[index] = newNode;
        numElements++;
    }

    // O(1) average lookup; returns nullptr gracefully for missing course case
    Course* search(const std::string& courseId) const {
        unsigned long index = djb2Hash(courseId) % tableSize;
        Node* current = buckets[index];

        while (current != nullptr) {
            if (current->course.courseId == courseId) {
                return &(current->course);
            }
            current = current->next;
        }
        return nullptr; // Gracefully handles missing course
    }

    size_t size() const { return numElements; }
    size_t bucketCount() const { return tableSize; }
    float currentLoadFactor() const { return static_cast<float>(numElements) / tableSize; }
    size_t getCollisionCount() const { return collisionCount; }
};

#endif // ENHANCED_HASH_TABLE_H