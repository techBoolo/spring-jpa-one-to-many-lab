package com.example.spring_jpa_one_to_many_lab.teacher;

import com.example.spring_jpa_one_to_many_lab.teacher.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
