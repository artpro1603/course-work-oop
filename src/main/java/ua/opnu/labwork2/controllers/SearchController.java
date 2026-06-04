package ua.opnu.labwork2.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Повнотекстовий пошук")
public class SearchController {

    @GetMapping("/search/courses")
    public ResponseEntity<String> searchCoursesByName(@RequestParam String query) {
        return ResponseEntity.ok("/search/courses?query= is OK");
    }

    @GetMapping("/search/courses/advanced")
    public ResponseEntity<String> advancedSearchCourses(@RequestParam String query) {
        return ResponseEntity.ok("/search/courses/advanced?query=&level= is OK");
    }

    @GetMapping("/search/students")
    public ResponseEntity<String> searchStudents(@RequestParam String query) {
        return ResponseEntity.ok("/search/students?query= is OK");
    }
}
