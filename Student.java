import java.util.Scanner;

public class Student{
    String name;
    int marks;

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        Student s2 = new Student();
        System.out.println("Student 1:");
        System.out.println("Enter name:");
        s1.name = sc.nextLine();
        System.out.println("Enter marks:");
        s1.marks = sc.nextInt();
        sc.nextLine();
        System.out.println("Student 2:");
        System.out.println("Enter name:");
        s2.name = sc.nextLine();
        System.out.println("Enter marks:");
        s2.marks = sc.nextInt();
        System.out.println("Student details");
        System.out.println("Student 1 details\n");
        s1.display();
        System.out.println("Student 2 details\n");
        s2.display();
        
        sc.close();
    }
}