import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    public void addStudent(){
        System.out.println("Enter ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Age: ");
        int age = input.nextInt();

        System.out.print("Enter GPA: ");
        double gpa = input.nextDouble();

        students.add(new Student(id,name,age,gpa));
        System.out.println("Student Added Successfully");
    }

    public  void displayAll(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        for (Student s : students){
            s.display();
        }
    }

    public void searchById(){
        System.out.println("Enter Student ID: ");
        int id = input.nextInt();

        for (Student s : students){
            if (s.getId() == id){
                s.display();
                return;
            }
        }
        System.out.println("Student not found!");
    }
    public void deleteById() {
        System.out.print("Enter Student ID to delete: ");
        int id = input.nextInt();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                System.out.println("Student deleted");
                return;
            }
        }
        System.out.println("Student not found");
    }
}
