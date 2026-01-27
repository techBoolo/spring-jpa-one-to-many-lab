package com.example.spring_jpa_one_to_many_lab.course.mapper;

import com.example.spring_jpa_one_to_many_lab.course.dto.CourseDetailResponseDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseRequestDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseResponseDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseUpdateDto;
import com.example.spring_jpa_one_to_many_lab.course.entity.Course;
import org.mapstruct.*;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    Course toEntity(CourseRequestDto courseRequestDto);

    CourseResponseDto toDto(Course course);

    CourseDetailResponseDto toDetailDto(Course course);

    List<CourseResponseDto> toDtoList(List<Course> course);

    List<CourseDetailResponseDto> toDetailDtoList(List<Course> course);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(CourseUpdateDto courseUpdateDto, @MappingTarget Course course);
}
