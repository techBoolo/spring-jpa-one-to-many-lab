package com.example.spring_jpa_one_to_many_lab.course;

import com.example.spring_jpa_one_to_many_lab.course.dto.CourseDetailResponseDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseRequestDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseResponseDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseUpdateDto;
import com.example.spring_jpa_one_to_many_lab.course.entity.Course;
import com.example.spring_jpa_one_to_many_lab.course.mapper.CourseMapper;
import com.example.spring_jpa_one_to_many_lab.teacher.TeacherRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final TeacherRepository teacherRepository;

    public CourseDetailResponseDto createCourse(CourseRequestDto courseRequestDto){
        Course course = courseMapper.toEntity(courseRequestDto);
        if(courseRequestDto.teacherId() != null){
            teacherRepository.findById(courseRequestDto.teacherId())
                    .ifPresent(course::setTeacher);
        }
        Course savedCourse = courseRepository.save(course);
        return courseMapper.toDetailDto(savedCourse);
    }

    public List<CourseDetailResponseDto> getCourses(){
        List<Course> courses = courseRepository.findAll();
        return courseMapper.toDetailDtoList(courses);
    }

    public CourseDetailResponseDto getCourse(Long id){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return courseMapper.toDetailDto(course);
    }

    public CourseDetailResponseDto updateCourse(Long id, CourseUpdateDto courseUpdateDto){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courseMapper.updateEntityFromDto(courseUpdateDto, course);

        if(courseUpdateDto.teacherId() != null){
            teacherRepository.findById(courseUpdateDto.teacherId())
                    .ifPresent(course::setTeacher);
        }

        Course updatedCourse = courseRepository.save(course);
        return courseMapper.toDetailDto(updatedCourse);
    }

    @Transactional
    public void deleteCourse(Long id){
        courseRepository.findById(id)
                .ifPresent(course -> {
                    course.setTeacher(null);
                    courseRepository.saveAndFlush(course);
                    courseRepository.delete(course);
                });
    }
}
