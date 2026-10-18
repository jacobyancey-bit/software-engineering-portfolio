#ifndef COURSE_H
#define COURSE_H

#include <string>
#include <vector>

struct Course {
    std::string courseId;
    std::string title;
    std::vector<std::string> prerequisites;

    Course() = default;
    Course(std::string id, std::string t, std::vector<std::string> prereqs)
        : courseId(id), title(t), prerequisites(prereqs) {
    }
};

#endif // COURSE_H
