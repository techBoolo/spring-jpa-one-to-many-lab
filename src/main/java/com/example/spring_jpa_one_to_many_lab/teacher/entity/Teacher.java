package com.example.spring_jpa_one_to_many_lab.teacher.entity;

import com.example.spring_jpa_one_to_many_lab.course.entity.Course;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SoftDelete;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "teachers")
@SoftDelete
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "teacher")
    private Set<Course> courses = new HashSet<>();

    public void addCourse(Course course){
        this.courses.add(course);
        course.setTeacher(this); // sync both sides
    }

    public void addCourses(Collection<Course> newCourses){
        if(newCourses != null) {
            newCourses.forEach(this::addCourse);
        }
    }

    public void setCourses(Set<Course> newCourses){
        if(this.courses != null){
            this.courses.forEach(course -> course.setTeacher(null));
        }
        if(newCourses != null) {
            this.courses = newCourses;
            newCourses.forEach(course -> course.setTeacher(this));
        }
    }

    public void removeCourse(Course course){
        this.courses.remove(course);
        course.setTeacher(null);
    }

    public void removeCourses(Collection<Course> courses){
        if(courses != null) {
            courses.forEach(this::removeCourse);
        }
    }

    public void removeAllCourses(){
        if(this.courses != null){
            // We create a temporary list to avoid ConcurrentModificationException
            // while iterating and removing
            for(Course course : new ArrayList<>(this.courses)){
                this.removeCourse(course);
            }
            // Finally, clear the set
            this.courses.clear();
        }
    }

}
