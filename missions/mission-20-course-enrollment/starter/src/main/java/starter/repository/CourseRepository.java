package starter.repository;

import starter.model.Course;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CourseRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Course> courseStore = new LinkedHashMap<>();
    private final Map<Long, Set<Long>> enrollmentStore = new LinkedHashMap<>();

    public Course saveCourse(String name, int capacity) {
        long id = sequence.incrementAndGet();
        Course course = new Course(id, name, capacity);
        courseStore.put(id, course);
        enrollmentStore.put(id, new LinkedHashSet<>());
        return course;
    }

    public Course findCourse(Long id) {
        return courseStore.get(id);
    }

    public Set<Long> students(Long courseId) {
        return enrollmentStore.get(courseId);
    }

    public int enrolledCount(Long courseId) {
        Set<Long> students = enrollmentStore.get(courseId);
        return students == null ? 0 : students.size();
    }
}
