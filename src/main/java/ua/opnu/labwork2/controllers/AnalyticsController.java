package ua.opnu.labwork2.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Аналітичні запити")
public class AnalyticsController {

    @GetMapping("/analytics/courses/count")
    public ResponseEntity<String> totalCoursesAmount() {
        return ResponseEntity.ok("/analytics/courses/count is OK");
    }

    @GetMapping("/analytics/students/count")
    public ResponseEntity<String> totalStudentsAmount() {
        return ResponseEntity.ok("/analytics/students/count is OK");
    }

    @GetMapping("/analytics/enrollments/active")
    public ResponseEntity<String> totalActiveEnrollments() {
        return ResponseEntity.ok("/analytics/enrollments/active is OK");
    }

    @GetMapping("/analytics/enrollments/completed")
    public ResponseEntity<String> totalCompletedCourses() {
        return ResponseEntity.ok("/analytics/enrollments/completed is OK");
    }

    @GetMapping("/analytics/courses/by-level")
    public ResponseEntity<String> totalCoursesByLevel() {
        return ResponseEntity.ok("/analytics/courses/by-level is OK");
    }
}
