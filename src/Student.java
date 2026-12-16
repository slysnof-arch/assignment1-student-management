/** A student with encapsulated, validated state. */
public class Student {
    private static final double MIN_GPA = 0.0;
    private static final double MAX_GPA = 4.0;
    private static final double HONORS_GPA = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }
    public int getCredits() { return credits; }

    public void setName(String name) { this.name = requireText(name, "Name"); }
    public void setId(String id) { this.id = requireText(id, "ID"); }
    public void setMajor(String major) { this.major = requireText(major, "Major"); }

    public void setGpa(double gpa) {
        if (!(gpa >= MIN_GPA && gpa <= MAX_GPA)) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Added credits must be positive");
        }
        setCredits(credits + c);
    }

    public void updateGPA(double newGPA) { setGpa(newGPA); }

    public boolean isHonors() { return gpa >= HONORS_GPA; }

    @Override
    public String toString() {
        return String.format("Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d}",
                name, id, major, gpa, credits);
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty");
        }
        return value.trim();
    }
}
