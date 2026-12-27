import java.util.ArrayList;
import java.util.List;

public class Course {
    private final University university;
    private final String uniqueNumber;
    private String name;
    private int weeklyDuration;
    private final List<Lecturer> lecturers = new ArrayList<>();

    public Course(University university, String uniqueNumber, String name, int hours) {
        this.university = java.util.Objects.requireNonNull(university);
        this.uniqueNumber = University.required(uniqueNumber);
        setName(name);
        setWeeklyDuration(hours);
        university.addCourse(this);
    }

    public University getUniversity() { return university; }

    void addLecturer(Lecturer lecturer) { lecturers.add(lecturer); }
    public List<Lecturer> getLecturers() { return List.copyOf(lecturers); }
    public String getUniqueNumber() { return uniqueNumber; }
    public int getWeeklyDuration() { return weeklyDuration; }
    public String getName() { return name; }

    public void setWeeklyDuration(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Часы в неделю должны быть положительными");
        weeklyDuration = hours;
    }

    public void setName(String name) { this.name = University.required(name); }
}
