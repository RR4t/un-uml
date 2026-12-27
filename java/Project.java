import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

public class Project {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private final Map<ResearchAssociate, Involvement> participants = new LinkedHashMap<>();

    public Project(String name, Date start, Date end) {
        setName(name);
        setDates(start, end);
        if (!hasValidDates()) throw new IllegalArgumentException("Некорректные даты проекта");
    }

    // Длительность в календарных днях, включая обе даты.
    public int getDuration() {
        if (!hasValidDates()) throw new IllegalStateException("Некорректные даты проекта");
        return Math.toIntExact(ChronoUnit.DAYS.between(startDate, endDate) + 1);
    }

    public boolean isCompleted() {
        return hasValidDates() && LocalDate.now().isAfter(endDate);
    }

    public String getName() { return name; }
    public final void setName(String name) { this.name = University.required(name); }

    public boolean hasValidDates() {
        return startDate != null && endDate != null && !startDate.isAfter(endDate);
    }

    public boolean hasParticipant(ResearchAssociate researcher) {
        return participants.containsKey(researcher);
    }

    public Involvement getInvolvement(ResearchAssociate researcher) {
        return participants.get(researcher);
    }

    private boolean canAssign(ResearchAssociate researcher, int hours) {
        return researcher != null && !researcher.getDepartments().isEmpty()
            && hasValidDates() && !hasParticipant(researcher) && hours > 0;
    }

    public boolean assign(ResearchAssociate researcher, int hours) {
        if (!canAssign(researcher, hours)) return false;
        new Involvement(researcher, this, hours);
        return true;
    }

    // Прямой вызов публичного конструктора тоже должен соблюдать правила UC-09.
    void register(Involvement involvement) {
        ResearchAssociate researcher = involvement.getResearcher();
        if (!canAssign(researcher, involvement.getHours()))
            throw new IllegalArgumentException("Недопустимое или повторное назначение");
        participants.put(researcher, involvement);
        researcher.addInvolvement(involvement);
    }

    public void setDates(Date start, Date end) {
        LocalDate first = toDay(start);
        LocalDate last = toDay(end);
        if (!participants.isEmpty() && (first == null || last == null || first.isAfter(last)))
            throw new IllegalArgumentException("Нельзя нарушить сроки проекта с участниками");
        startDate = first;
        endDate = last;
    }

    private static LocalDate toDay(Date value) {
        if (value == null) return null;
        return java.time.Instant.ofEpochMilli(value.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
