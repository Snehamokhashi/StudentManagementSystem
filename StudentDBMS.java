import java.util.*;
interface DatabaseOperations {
    void addStudent(Student s);
    void updateStudent(int id, String name, String course, double marks);
    void deleteStudent(int id);
    void viewStudents();
}
class Person
{
    protected String name;
    Person() {}

    Person(String name) {
        this.name = name;
    }
    void display() {
        System.out.println("Person Name: " + name);
    }
}
class Student extends Person
{
    private int id;
    private String course;
    private double marks;
    public Student(int id, String name, String course, double marks)
    {
        super(name);
        this.id = id;
        this.course = course;
        this.marks = marks;
    }
    public int getId()
    { return id;
    }
    public String getCourse()
    {
        return course;
    }
    public double getMarks()
    {
        return marks;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setCourse(String course)
    {
        this.course = course;
    }
    public void setMarks(double marks)
    {
        this.marks = marks;
    }

    @Override
    void display()
    {
        System.out.println("ID: " + id + ", Name: " + name + ", Course: " + course + ", Marks: " + marks);
    }
    void display(String message) {
        System.out.println(message + " -> " + name + " (" + id + ")");
    }
}
class Teacher extends Person
{
    private String subject;

    Teacher(String name, String subject)
    {
        super(name);
        this.subject = subject;
    }

    @Override
    void display() {
        System.out.println("Teacher Name: " + name + ", Subject: " + subject);
    }
}

class StudentDatabase implements DatabaseOperations {

    private ArrayList<Student> list = new ArrayList<>();

    @Override
    public void addStudent(Student s)
    {
        list.add(s);
        System.out.println("✔ Student Added Successfully!");
    }

    @Override
    public void updateStudent(int id, String name, String course, double marks)
    {
        for (Student s : list)
        {
            if (s.getId() == id)
            {
                s.setName(name);
                s.setCourse(course);
                s.setMarks(marks);
                System.out.println("✔ Student Updated!");
                return;
            }
        }
        System.out.println("✘ No student found with ID: " + id);
    }

    @Override
    public void deleteStudent(int id) {
        Iterator<Student> it = list.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getId() == id) {
                it.remove();
                System.out.println("✔ Student Deleted!");
                return;
            }
        }
        System.out.println("✘ No student found with ID: " + id);
    }

    @Override
    public void viewStudents()
    {
        if (list.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n---- Student Records ----");
        for (Student s : list) {
            s.display();
        }
    }
}
public class StudentDBMS
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        StudentDatabase db = new StudentDatabase();

        while (true)
        {
            System.out.println("\n===== Student Database Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice)
            {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    db.addStudent(new Student(id, name, course, marks));
                    break;

                case 2:
                    db.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String uname = sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String ucourse = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double umarks = sc.nextDouble();

                    db.updateStudent(uid, uname, ucourse, umarks);
                    break;

                case 4:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();
                    db.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}