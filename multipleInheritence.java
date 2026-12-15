interface myinterface {
    void display();
}
interface myinterface2 {
    void display();
}


public class multipleInheritence implements myinterface, myinterface2 {

    public void display() {
        System.out.println("Display");
    }

    public static void main(String[] args) {
        multipleInheritence obj = new multipleInheritence();
        obj.display();
    }
}
