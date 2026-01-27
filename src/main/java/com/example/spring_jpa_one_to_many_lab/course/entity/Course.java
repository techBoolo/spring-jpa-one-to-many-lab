package com.example.spring_jpa_one_to_many_lab.course.entity;

import com.example.spring_jpa_one_to_many_lab.teacher.entity.Teacher;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SoftDelete;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@SoftDelete
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;
}
