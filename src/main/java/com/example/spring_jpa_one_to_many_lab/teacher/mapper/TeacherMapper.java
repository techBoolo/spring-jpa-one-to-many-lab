package com.example.spring_jpa_one_to_many_lab.teacher.mapper;

import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherRequestDto;
import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherResponseDto;
import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherUpdateDto;
import com.example.spring_jpa_one_to_many_lab.teacher.entity.Teacher;
import jakarta.validation.constraints.Null;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    Teacher toEntity(TeacherRequestDto teacherRequestDto);

    TeacherResponseDto toDto(Teacher teacher);

    List<TeacherResponseDto> toDtoList(List<Teacher> teachers);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(TeacherUpdateDto teacherUpdateDto, @MappingTarget Teacher teacher);
}
