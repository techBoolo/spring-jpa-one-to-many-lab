package com.example.spring_jpa_one_to_many_lab.teacher.dto;

import com.example.spring_jpa_one_to_many_lab.course.dto.CourseResponseDto;

import java.util.Set;

public record TeacherResponseDto(
        Long id,
        String name,
        Set<CourseResponseDto> courses
) {
}
