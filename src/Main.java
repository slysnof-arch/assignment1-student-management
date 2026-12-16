/** Driver program. */
public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Aruzhan Sadykova", "S001", "Computer Science"),
            new Student("Daniyar Akhmetov", "S002", "Software Engineering"),
            new Student("Madina Omarova", "S003", "Data Science"),
            new Student("Timur Kim", "S004", "Cybersecurity"),
            new Student("Alina Petrova", "S005", "Information Systems")
        };
        double[] gpas = {3.80, 3.10, 3.95, 2.75, 3.50};
        int[] credits = {60, 45, 75, 30, 90};

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }

        System.out.println("=== All students ===");
        for (Student s : students) {
            System.out.println(s);
        }

        Course course = new Course("Object-Oriented Programming", "Dr. Smith", students.length);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== Course ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent().getName());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n=== Array processing ===");
        System.out.println("Top student: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));

        System.out.println("\n=== Error handling ===");
        try {
            students[0].updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            course.addStudent(students[0], 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
