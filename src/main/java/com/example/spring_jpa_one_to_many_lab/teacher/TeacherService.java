package com.example.spring_jpa_one_to_many_lab.teacher;

import com.example.spring_jpa_one_to_many_lab.course.CourseRepository;
import com.example.spring_jpa_one_to_many_lab.course.entity.Course;
import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherRequestDto;
import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherResponseDto;
import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherUpdateDto;
import com.example.spring_jpa_one_to_many_lab.teacher.entity.Teacher;
import com.example.spring_jpa_one_to_many_lab.teacher.mapper.TeacherMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;
    private final CourseRepository courseRepository;

    @Transactional
    public TeacherResponseDto createTeacher(TeacherRequestDto teacherRequestDto){
        Teacher teacher = teacherMapper.toEntity(teacherRequestDto);
        if(teacherRequestDto.courseIds() != null){
            List<Course> courses = courseRepository.findAllById(teacherRequestDto.courseIds());
            courses.forEach(teacher::addCourse);
        }
        Teacher savedTeacher = teacherRepository.save(teacher);
        //since we have used @Transactional saving the teacher only will save the courses
        return teacherMapper.toDto(savedTeacher);
    }

    public List<TeacherResponseDto> getTeachers(){
        List<Teacher> teachers = teacherRepository.findAll();
        return teacherMapper.toDtoList(teachers);
    }

    public TeacherResponseDto getTeacher(Long id){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        return teacherMapper.toDto(teacher);
    }

    @Transactional
    public TeacherResponseDto updateTeacher(Long id, TeacherUpdateDto teacherUpdateDto){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        teacherMapper.updateEntityFromDto(teacherUpdateDto, teacher);

        if(teacherUpdateDto.courseIds() != null){
            List<Course> courses = courseRepository.findAllById(teacherUpdateDto.courseIds());
            teacher.setCourses(new HashSet<>(courses));
        }
        Teacher updatedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toDto(updatedTeacher);
    }

    @Transactional
    public TeacherResponseDto partialUpdate(Long id, TeacherUpdateDto teacherUpdateDto){

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        teacherMapper.updateEntityFromDto(teacherUpdateDto, teacher);

        if(teacherUpdateDto.courseRemoveIds() != null){
            List<Course> removeCourses = courseRepository.findAllById(teacherUpdateDto.courseRemoveIds());
            removeCourses.forEach(teacher::removeCourse);
        }
        if(teacherUpdateDto.courseAddIds() != null){
            List<Course> addCourses = courseRepository.findAllById(teacherUpdateDto.courseAddIds());
            addCourses.forEach(teacher::addCourse);
        }

        Teacher updatedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toDto(updatedTeacher);
    }

    public void deleteTeacher(Long id){
        Teacher teacher = teacherRepository.findById(id).orElseThrow();
        teacher.removeAllCourses();
        teacherRepository.delete(teacher);
    }
}

