package com.example.spring_jpa_one_to_many_lab.teacher.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Set;

public record TeacherRequestDto(
        String name,

        @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        Set<Long> courseIds
) {
}
