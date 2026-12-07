import java.time.LocalDate;

class Student{
    long id;
    String name;
    String program;

    Student(long id, String name, String program){
        this.id = id;
        this.name = name;
        this.program = program;
    }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Program=" + program + "]";
    }
}

class Instructor {
    long id;
    String name;
    String department;
    String title;

     Instructor(long id, String name, String department, String title) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Instructor [ID=" + id + ", Name=" + title + " " + name + ", Dept=" + department + "]";
    }
}
class Course {
    long id;
    String syllabus;
    String title;
    String credits;
    String prerequisite;

    Course(long id, String syllabus, String title, String credits, String prerequisite) {
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }

    @Override
    public String toString() {
        return "Course [ID=" + id + ", Title=" + title + ", Credits=" + credits + "]";
    }
}



class CourseOffering {
    private Student student;
    private Instructor instructor;
    private Course course;
    private LocalDate time;
    private long sectionNo;
    private long roomId;
    private long year;
    private String semester;

    public CourseOffering(Student student, Instructor instructor, Course course,
                          LocalDate time, long sectionNo, long roomId, long year, String semester) {
        this.student = student;
        this.instructor = instructor;
        this.course = course;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;
    }

    public void displayOfferingDetails() {
        System.out.println("=== Course Offering Details ===");
        System.out.println();
        System.out.println("Course: " + course + " (Section: " + sectionNo + ")");
        System.out.println("Instructor: " + instructor + " " + instructor);
        System.out.println("Enrolled Student: " + student+ " (" + student + ")");
        System.out.println("Schedule: " + semester + " " + year + " | Date: " + time + " | Room: " + roomId);
    }
}




public class librarySys {
    static void main(String[] args) {
        Student student1 = new Student(2024001, "Tamanna -E-Jannat", "BsC");
        Instructor instructor1 = new Instructor(501, "Fazle Rabbi Rakib", "Sostware Engineering", "Professor");
        Course course1 = new Course(101, "OOP", "Object Oriented Programming", "3.0", "Structured Programming");
        CourseOffering offering1 = new CourseOffering(
                student1,
                instructor1,
                course1,
                LocalDate.of(2025, 1, 15),
                1,
                304,
                2025,
                "SP"
        );

        offering1.displayOfferingDetails();
    }

}
