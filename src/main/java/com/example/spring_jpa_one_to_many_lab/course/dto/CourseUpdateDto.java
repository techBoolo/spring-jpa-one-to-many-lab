package com.example.spring_jpa_one_to_many_lab.course.dto;

public record CourseUpdateDto(
        String name,
        Long teacherId
) {
}
