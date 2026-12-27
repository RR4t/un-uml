import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    private String researchArea;
    private final List<Department> departments = new ArrayList<>();
    private final List<Involvement> involvements = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String area) {
        super(ssNo, name, email);
        setResearchArea(area);
    }

    void addDepartment(Department department) { departments.add(department); }
    void addInvolvement(Involvement involvement) { involvements.add(involvement); }

    public List<Project> getProjects() {
        List<Project> projects = new ArrayList<>();
        for (Involvement participation : involvements) projects.add(participation.getProject());
        return List.copyOf(projects);
    }

    public List<Department> getDepartments() { return List.copyOf(departments); }
    public String getResearchArea() { return researchArea; }
    public void setResearchArea(String area) { researchArea = University.required(area); }
}
