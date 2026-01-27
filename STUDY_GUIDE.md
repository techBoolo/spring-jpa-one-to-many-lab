# Study Guide: Spring JPA One-to-Many Implementation

This guide provides a deep dive into the implementation details of the One-to-Many relationship in this lab.

## 1. The Entity Mapping

In JPA, a One-to-Many relationship is usually bidirectional to allow navigation from both sides.

### The Parent Side (`Teacher`)
The parent side uses the `@OneToMany` annotation. It is typically the **inverse side** of the relationship.

```java
@OneToMany(mappedBy = "teacher")
private Set<Course> courses = new HashSet<>();
```
- **`mappedBy = "teacher"`**: This tells JPA that the `Course` entity owns the relationship via its `teacher` field. This is crucial for performance as it avoids an extra join table.

### The Child Side (`Course`)
The child side uses the `@ManyToOne` annotation. It is the **owning side** of the relationship.

```java
@ManyToOne
@JoinColumn(name = "teacher_id")
private Teacher teacher;
```
- **`@JoinColumn`**: Specifies the foreign key column in the `courses` table.

---

## 2. Maintaining Bidirectional Consistency

One of the most common mistakes in JPA is only updating one side of a bidirectional relationship. This project uses **Helper Methods** in the `Teacher` entity to ensure both sides are synchronized.

```java
public void addCourse(Course course) {
    this.courses.add(course);
    course.setTeacher(this); // Important: Sync the child side
}

public void removeCourse(Course course) {
    this.courses.remove(course);
    course.setTeacher(null); // Important: Clear the child side
}
```

### Why use helper methods?
- Ensures data consistency in memory before the transaction is committed.
- Prevents weird bugs where the parent knows about the child but the child doesn't know about the parent.

---

## 3. Soft Delete (`@SoftDelete`)

This project utilizes Hibernate's modern `@SoftDelete` annotation.

```java
@Entity
@SoftDelete
public class Teacher { ... }
```
- When `repository.delete(entity)` is called, Hibernate executes an `UPDATE` statement setting a `deleted` flag (usually) instead of a `DELETE` statement.
- Queries (`findAll`, `findById`) automatically filter out "deleted" records.

---

## 4. Relationship Management via DTOs

The `TeacherService` demonstrates how to handle updates to the collection of courses.

### Full Update (`PUT`)
In `updateTeacher`, we replace the entire collection:
```java
if(teacherUpdateDto.courseIds() != null){
    List<Course> courses = courseRepository.findAllById(teacherUpdateDto.courseIds());
    teacher.setCourses(new HashSet<>(courses));
}
```

### Partial Update (`PATCH`)
In `partialUpdate`, we specifically add or remove items using the helper methods:
```java
if(teacherUpdateDto.courseRemoveIds() != null){
    List<Course> removeCourses = courseRepository.findAllById(teacherUpdateDto.courseRemoveIds());
    removeCourses.forEach(teacher::removeCourse);
}
if(teacherUpdateDto.courseAddIds() != null){
    List<Course> addCourses = courseRepository.findAllById(teacherUpdateDto.courseAddIds());
    addCourses.forEach(teacher::addCourse);
}
```

---

## 5. MapStruct Integration

MapStruct is used to convert between Entities and DTOs. Note the use of `NullValuePropertyMappingStrategy.IGNORE` for partial updates:

```java
@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
void updateEntityFromDto(TeacherUpdateDto teacherUpdateDto, @MappingTarget Teacher teacher);
```
This ensures that if a field in the DTO is `null`, the corresponding field in the Entity is not overwritten during a PATCH request.

---

## 6. Key Takeaways for Students

1.  **Always use helper methods** for bidirectional relationships.
2.  **Define ownership** clearly using `mappedBy`.
3.  **Soft delete** is a standard requirement in enterprise apps; `@SoftDelete` makes it easy.
4.  **Use `@Transactional`** on service methods that modify multiple database rows or manage complex relationships.
