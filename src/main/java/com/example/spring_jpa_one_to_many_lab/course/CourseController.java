package com.example.spring_jpa_one_to_many_lab.course;

import com.example.spring_jpa_one_to_many_lab.course.dto.CourseDetailResponseDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseRequestDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseResponseDto;
import com.example.spring_jpa_one_to_many_lab.course.dto.CourseUpdateDto;
import com.example.spring_jpa_one_to_many_lab.course.entity.Course;
import com.example.spring_jpa_one_to_many_lab.course.mapper.CourseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
    private final CourseMapper courseMapper;

    @GetMapping
    public List<CourseDetailResponseDto> getCourses(){
       return courseService.getCourses();
    }

    @PostMapping
    public CourseDetailResponseDto createCourse(@RequestBody CourseRequestDto courseRequestDto){
        return courseService.createCourse(courseRequestDto);
    }

    @GetMapping("/{id}")
    public CourseDetailResponseDto getCourse(@PathVariable Long id){
        return courseService.getCourse(id);
    }

    @PatchMapping("/{id}")
    public CourseDetailResponseDto update(@PathVariable Long id, @RequestBody CourseUpdateDto courseUpdateDto) {
        return courseService.updateCourse(id, courseUpdateDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
    }
}

