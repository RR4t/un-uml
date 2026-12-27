import java.util.Objects;

public class Involvement {
    private int hours;
    private final ResearchAssociate researcher;
    private final Project project;

    public Involvement(ResearchAssociate researcher, Project project, int hours) {
        this.researcher = Objects.requireNonNull(researcher);
        this.project = Objects.requireNonNull(project);
        setHours(hours);
        project.register(this);
    }

    public Project getProject() { return project; }
    public ResearchAssociate getResearcher() { return researcher; }
    public int getHours() { return hours; }

    public final void setHours(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Часы участия должны быть положительными");
        this.hours = hours;
    }
}
