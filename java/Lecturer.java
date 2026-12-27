import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Lecturer extends ResearchAssociate {
    private final Set<Course> courses = new LinkedHashSet<>();

    public Lecturer(int ssNo, String name, String email, String area) {
        super(ssNo, name, email, area);
    }

    public void teachCourse(Course course) {
        if (getDepartments().isEmpty())
            throw new IllegalStateException("Сначала закрепите преподавателя за кафедрой");
        university.addCourse(course);
        if (courses.add(course)) course.addLecturer(this);
    }

    public List<Course> getCourses() { return List.copyOf(courses); }
}
