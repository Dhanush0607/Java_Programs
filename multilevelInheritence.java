class Grandparent{
    void display(){
        System.out.println("Grand parents");
    }
}

class Parent extends Grandparent {
    void display(){
        System.out.println("parents");
    }
}

class child extends Parent{
    void display(){
        System.out.println("Children inherits");
    }
}

public class multilevelInheritence {
    public static void main(String[] args) {
        Grandparent gp =  new child();
        gp.display();
        //child ch = new child();
        //ch.display();
    }
}
