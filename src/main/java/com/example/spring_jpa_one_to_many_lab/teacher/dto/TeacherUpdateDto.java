package com.example.spring_jpa_one_to_many_lab.teacher.dto;

import java.util.Set;

public record TeacherUpdateDto(
        String name,
        Set<Long> courseIds,
        Set<Long> courseAddIds,
        Set<Long> courseRemoveIds
) {
}
