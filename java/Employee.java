public abstract class Employee {
    private final int ssNo;
    private String name;
    private String email;
    University university;
    Faculty ledFaculty;

    protected Employee(int ssNo, String name, String email) {
        if (ssNo <= 0) throw new IllegalArgumentException("Социальный код должен быть положительным");
        this.ssNo = ssNo;
        setName(name);
        setEmail(email);
    }

    public int getSsNo() { return ssNo; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public void setName(String name) { this.name = University.required(name); }
    public final void setEmail(String email) {
        String address = University.required(email);
        String label = "[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?";
        String local = "[A-Za-z0-9_%+-]+(?:\\.[A-Za-z0-9_%+-]+)*";
        if (address.length() > 254 || address.indexOf('@') > 64
                || !address.matches(local + "@" + label + "(?:\\." + label + ")+"))
            throw new IllegalArgumentException("Некорректная электронная почта");
        this.email = address;
    }
}
