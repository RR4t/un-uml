import java.util.Scanner;
import java.sql.Date;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--demo")) {
            demo();
            return;
        }
        try (Scanner input = new Scanner(System.in, "UTF-8")) {
            interactive(input);
        } catch (java.util.NoSuchElementException end) {
            System.out.println("Ввод завершён.");
        }
    }

    private static String read(Scanner input, String prompt) {
        System.out.println(prompt);
        return University.required(input.nextLine());
    }

    private static void interactive(Scanner input) {
        University u = new University();
        Faculty f = new Faculty("ФКН");
        Department dept = new Department("Анализ данных", "ул. Научная, 2");
        u.addFaculty(f);
        f.addDepartment(dept);
        Employee dean = new AdministrativePersonnel(101, "Ирина Орлова", "dean@example.org");
        u.registerEmployee(dean);
        f.setDean(dean);
        Lecturer teacher = new Lecturer(102, "Анна Белова", "anna@example.org", "Моделирование");
        u.registerEmployee(teacher);
        dept.attach(teacher);
        Course course = new Course(u, "IS-01", "Проектирование систем", 4);
        teacher.teachCourse(course);
        ResearchAssociate r = teacher;
        LocalDate now = LocalDate.now();
        Project p = new Project("Анализ посещаемости", Date.valueOf(now), Date.valueOf(now.plusDays(29)));
        System.out.println("Университетская информационная система");
        System.out.println("1 — новый сотрудник   2 — назначить на проект   3 — изменить часы");
        System.out.println("4 — проекты   5 — выбрать сотрудника   6 — сведения   7 — демо   0 — выход");
        while (true) {
            u.validate();
            System.out.println("[" + r.getName() + " / " + p.getName() + "] Выберите действие");
            if (!input.hasNextLine()) return;
            try {
                String choice = input.nextLine().strip();
                switch (choice) {
                    case "0": return;
                    case "1":
                        int id = Integer.parseInt(read(input, "Социальный код (целое число)"));
                        ResearchAssociate next = new ResearchAssociate(id, read(input, "Имя"),
                                read(input, "Электронная почта"), read(input, "Область исследований"));
                        u.registerEmployee(next);
                        dept.attach(next);
                        r = next;
                        System.out.println("Сотрудник закреплён за кафедрой «" + dept.getName() + "».");
                        break;
                    case "2":
                        int hours = Integer.parseInt(read(input, "Количество часов"));
                        show("Назначение", p.assign(r, hours));
                        break;
                    case "3":
                        Involvement participation = p.getInvolvement(r);
                        if (participation == null) throw new IllegalArgumentException("Сначала назначьте сотрудника");
                        participation.setHours(Integer.parseInt(read(input, "Новое число часов")));
                        System.out.println("Нагрузка изменена.");
                        break;
                    case "4":
                        if (r.getProjects().isEmpty()) System.out.println("Нет назначений.");
                        for (Project item : r.getProjects())
                            System.out.println(item.getName() + " — " + item.getInvolvement(r).getHours() + " ч.");
                        break;
                    case "5":
                        for (ResearchAssociate person : dept.getResearchers())
                            System.out.println(person.getSsNo() + "  " + person.getName());
                        int code = Integer.parseInt(read(input, "Код сотрудника"));
                        ResearchAssociate found = null;
                        for (ResearchAssociate person : dept.getResearchers())
                            if (person.getSsNo() == code) found = person;
                        if (found == null) throw new IllegalArgumentException("Сотрудник не найден");
                        r = found;
                        break;
                    case "6":
                        System.out.println(f.getName() + ", декан — " + f.getDean().getName());
                        System.out.println("Сотрудников — " + u.getEmployeeCount());
                        System.out.println(teacher.getName() + " ведёт курс «" + course.getName() + "».");
                        break;
                    case "7": demo(); break;
                    default: System.out.println("Выберите пункт от 0 до 7.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Требуется целое число.");
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private static void demo() {
        System.out.println("Университетская информационная система");
        University university = new University();
        Faculty faculty = new Faculty("Факультет компьютерных наук");
        university.addFaculty(faculty);
        Department systems = new Department("Информационные системы", "ул. Научная, 1");
        Department data = new Department("Анализ данных", "ул. Научная, 2");
        faculty.addDepartment(systems);
        faculty.addDepartment(data);

        Employee dean = new AdministrativePersonnel(101, "Ирина Орлова", "dean@example.org");
        Lecturer lecturer = new Lecturer(102, "Анна Белова", "anna@example.org", "Моделирование");
        ResearchAssociate researcher = new ResearchAssociate(103, "Иван Соколов",
                "ivan@example.org", "Статистика");
        university.registerEmployee(dean);
        university.registerEmployee(lecturer);
        university.registerEmployee(researcher);
        faculty.setDean(dean);
        lecturer.setEmail("belova@example.org");
        researcher.setResearchArea("Анализ данных");
        systems.attach(lecturer);
        data.attach(lecturer);

        System.out.println("\nUC-01–07. Структура и сотрудники");
        System.out.println(faculty.getName() + ". Декан — " + faculty.getDean().getName());
        for (Department dept : faculty.getDepartments())
            System.out.println("  " + dept.getName() + ", " + dept.getAddress());
        System.out.println("Сотрудников в университете — " + university.getEmployeeCount());
        System.out.printf("%s (%s) работает на двух кафедрах.%n", lecturer.getName(), lecturer.getEmail());

        System.out.println("\nUC-08–11. Участие в проекте");
        LocalDate today = LocalDate.now();
        Date start = Date.valueOf(today);
        Date end = Date.valueOf(today.plusDays(29));
        Project project = new Project("Анализ посещаемости", start, end);
        System.out.println("Проект «" + project.getName() + "», дней — " + project.getDuration());
        show("Сотрудник без кафедры", project.assign(researcher, 20));
        data.attach(researcher);
        project.setDates(end, start);
        show("Перепутаны даты проекта", project.assign(researcher, 20));
        project.setDates(start, end);
        show("Указано ноль часов", project.assign(researcher, 0));
        show("Иван Соколов, 20 часов", project.assign(researcher, 20));
        show("Повторное назначение Ивана", project.assign(researcher, 10));
        show("Анна Белова, 12 часов", project.assign(lecturer, 12));
        project.getInvolvement(researcher).setHours(24);
        System.out.println("Нагрузка после изменения");
        for (ResearchAssociate person : new ResearchAssociate[]{researcher, lecturer}) {
            for (Project p : person.getProjects())
                System.out.printf("  %s — %s, %d ч.%n", person.getName(), p.getName(),
                        p.getInvolvement(person).getHours());
        }

        System.out.println("\nUC-12–14. Учебные курсы");
        Course course = new Course(university, "IS-01", "Проектирование информационных систем", 2);
        course.setWeeklyDuration(4);
        lecturer.teachCourse(course);
        university.validate();
        for (Course c : lecturer.getCourses())
            System.out.printf("%s ведёт курс %s «%s», %d ч. в неделю.%n",
                    lecturer.getName(), c.getUniqueNumber(), c.getName(), c.getWeeklyDuration());
    }

    private static void show(String scenario, boolean assigned) {
        System.out.println(scenario + " — " + (assigned ? "назначено" : "отказ"));
    }
}
