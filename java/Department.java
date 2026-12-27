import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Department {
    private String name;
    private String address;
    Faculty faculty;
    private final Set<ResearchAssociate> researchers = new LinkedHashSet<>();

    public Department(String name, String address) {
        setName(name);
        setAddress(address);
    }

    public String getAddress() { return address; }
    public String getName() { return name; }
    public void setName(String name) { this.name = University.required(name); }
    public void setAddress(String address) { this.address = University.required(address); }
    public List<ResearchAssociate> getResearchers() { return List.copyOf(researchers); }

    public void attach(ResearchAssociate researcher) {
        if (faculty == null || faculty.university == null || researcher.university != faculty.university)
            throw new IllegalArgumentException("Кафедра и сотрудник должны быть в одном университете");
        if (researchers.add(researcher)) researcher.addDepartment(this);
    }
}
