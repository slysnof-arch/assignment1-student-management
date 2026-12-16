/** A course that holds an array of students. */
public class Course {
    private String courseName;
    private String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive");
        }
        setCourseName(courseName);
        setInstructor(instructor);
        this.students = new Student[size];
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }

    /** Returns a copy so the internal array cannot be changed from outside. */
    public Student[] getStudents() { return students.clone(); }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        this.courseName = courseName.trim();
    }

    public void setInstructor(String instructor) {
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        this.instructor = instructor.trim();
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        if (students[index] != null) {
            throw new IllegalStateException("Index " + index + " is already taken");
        }
        students[index] = s;
    }

    /** Average GPA of enrolled students, or 0.0 if the course is empty. */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /** Student with the most credits, or null if the course is empty. */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("Course: ").append(courseName)
              .append(", Instructor: ").append(instructor);
        for (Student s : students) {
            if (s != null) {
                result.append(System.lineSeparator()).append("  ").append(s);
            }
        }
        return result.toString();
    }
}
