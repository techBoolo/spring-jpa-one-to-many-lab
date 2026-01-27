package com.example.spring_jpa_one_to_many_lab.course.dto;

import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherDetailResponseDto;

public record CourseDetailResponseDto (
        Long id,
        String name,
        TeacherDetailResponseDto teacher
){
}
