package com.example.spring_jpa_one_to_many_lab.course.dto;

public record CourseRequestDto(
        String name,
        Long teacherId // optional if we planned to assign teacher
) {
}
