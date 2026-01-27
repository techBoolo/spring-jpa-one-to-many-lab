package com.example.spring_jpa_one_to_many_lab.teacher;

import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherRequestDto;
import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherResponseDto;
import com.example.spring_jpa_one_to_many_lab.teacher.dto.TeacherUpdateDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    public TeacherResponseDto createTeacher(@RequestBody TeacherRequestDto teacherRequestDto) {
        return teacherService.createTeacher(teacherRequestDto);
    }

    @GetMapping
    public List<TeacherResponseDto> getTeachers() {
        return teacherService.getTeachers();
    }

    @GetMapping("/{id}")
    public TeacherResponseDto getTeacherById(@PathVariable Long id) {
        return teacherService.getTeacher(id);
    }

    @PutMapping("/{id}")
    public TeacherResponseDto updateTeacher(@PathVariable Long id, @RequestBody TeacherUpdateDto teacherUpdateDto) {
        return teacherService.updateTeacher(id, teacherUpdateDto);
    }

    @PatchMapping("/{id}")
    public TeacherResponseDto partialUpdateTeacher(@PathVariable Long id, @RequestBody TeacherUpdateDto teacherUpdateDto){
        return teacherService.partialUpdate(id, teacherUpdateDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }
}

