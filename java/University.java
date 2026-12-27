import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class University {
    private final List<Faculty> faculties = new ArrayList<>();
    private final Map<Integer, Employee> employees = new HashMap<>();
    private final Map<String, Course> courses = new HashMap<>();

    public Faculty getFaculty(String name) {
        for (Faculty faculty : faculties) {
            if (faculty.getName().equalsIgnoreCase(name.trim())) return faculty;
        }
        return null;
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public void registerEmployee(Employee employee) {
        Objects.requireNonNull(employee);
        Employee existing = employees.get(employee.getSsNo());
        if (existing == employee) return;
        if (existing != null || employee.university != null)
            throw new IllegalArgumentException("Сотрудник уже зарегистрирован или социальный код занят");
        employees.put(employee.getSsNo(), employee);
        employee.university = this;
    }

    public void addFaculty(Faculty faculty) {
        if (faculties.contains(faculty)) return;
        if (faculty.university != null || getFaculty(faculty.getName()) != null)
            throw new IllegalArgumentException("Факультет уже существует или принадлежит другому университету");
        faculties.add(faculty);
        faculty.university = this;
    }

    public void addCourse(Course course) {
        if (course.getUniversity() != this)
            throw new IllegalArgumentException("Курс принадлежит другому университету");
        Course existing = courses.putIfAbsent(course.getUniqueNumber(), course);
        if (existing != null && existing != course)
            throw new IllegalArgumentException("Номер курса уже занят");
    }

    // Проверка завершённого состояния после сборки графа объектов.
    public void validate() {
        if (faculties.isEmpty()) throw new IllegalStateException("Нет факультетов");
        for (Faculty f : faculties) {
            if (f.getDean() == null || f.getDepartments().isEmpty())
                throw new IllegalStateException("Факультету нужны декан и кафедра");
        }
        for (Employee e : employees.values()) {
            if (e instanceof ResearchAssociate && ((ResearchAssociate) e).getDepartments().isEmpty())
                throw new IllegalStateException("Научному сотруднику нужна кафедра");
            if (e instanceof Lecturer && ((Lecturer) e).getCourses().isEmpty())
                throw new IllegalStateException("Преподавателю нужен курс");
        }
    }

    static String required(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Заполните обязательное поле");
        return value.strip();
    }
}
