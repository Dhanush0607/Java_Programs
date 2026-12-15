import java.util.Scanner;
class Person{
    int age;
    String name,gender;

    Person(int age, String name, String gender){
        this.age = age;
        this.name = name;
        this.gender = gender;
    }
    void displayPerson(){
        System.out.println("\n++++++++++Employee details+++++++ \nName:"+name+"\nAge:"+age+"\nGender:"+gender);
    }
}

class Employee extends Person{
    int id;
    String dept;
    double salary;

    Employee(int id,String dept,Double salary,int age,String name, String gender){
        super(age, name, gender);
        this.id = id;
        this.dept = dept;
        this.salary = salary;
    }
    void displayEmp(){
        displayPerson();
        System.out.println("Id:"+id+"\nDepartment:"+dept+"\nSalary:"+salary);
    }
}

class Manager extends Employee{
    String designation;
    double bonus;

    Manager(int id,String dept,Double salary,int age,String name, String gender,String designation,double bonus){
        super(id, dept, salary, age, name, gender);
        this.designation = designation;
        this.bonus =bonus;
    }

    void displayManager(){
        displayEmp();
        System.out.println("Designation:"+designation+"\nBonus:"+bonus+"\nTotal Salary:"+(salary+bonus));
    }
}

public class empMultilevel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age, id;
        String name, gender, dept, designation;
        System.out.print("Enter age: ");
        age = sc.nextInt();
        System.out.print("Enter id: ");
        id = sc.nextInt();
        System.out.print("Enter name: ");
        name = sc.next();
        System.out.print("Enter gender: ");
        gender = sc.next();
        System.out.print("Enter department: ");
        dept = sc.next();
        System.out.print("Enter designation: ");
        designation = sc.next();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();    
        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();
        Manager m = new Manager(id, dept, salary, age, name, gender, designation, bonus);


        m.displayManager();
        sc.close();
    }
}
