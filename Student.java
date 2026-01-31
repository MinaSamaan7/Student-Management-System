public class Student {
    private int id;
    private String name ;
    private int age;
    private double gpa;

    public Student(int id , String name, int age , double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;

    }

    public int getId() {
        return id;
    }

    public void display() {
        System.out.println("ID   : " + id);
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
        System.out.println("GPA  : " + gpa);
        System.out.println("----------------------");
    }
    public void update(String name , int age , double gpa){
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
}
