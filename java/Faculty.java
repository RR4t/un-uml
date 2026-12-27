import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Employee dean;
    private final List<Department> departments = new ArrayList<>();
    University university;

    public Faculty(String name) { setName(name); }
    public Employee getDean() { return dean; }

    public void setDean(Employee candidate) {
        if (candidate == null || university == null || candidate.university != university)
            throw new IllegalArgumentException("Декан должен работать в этом университете");
        if (candidate.ledFaculty != null && candidate.ledFaculty != this)
            throw new IllegalArgumentException("Сотрудник уже возглавляет другой факультет");
        if (dean != null) dean.ledFaculty = null;
        dean = candidate;
        candidate.ledFaculty = this;
    }

    public List<Department> getDepartments() { return List.copyOf(departments); }

    public void addDepartment(Department department) {
        if (departments.contains(department)) return;
        if (department.faculty != null)
            throw new IllegalArgumentException("Кафедра уже принадлежит другому факультету");
        departments.add(department);
        department.faculty = this;
    }

    public String getName() { return name; }

    public void setName(String name) {
        String newName = University.required(name);
        Faculty existing = university == null ? null : university.getFaculty(newName);
        if (existing != null && existing != this)
            throw new IllegalArgumentException("Название факультета занято");
        this.name = newName;
    }
}
