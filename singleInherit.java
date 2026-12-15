class animal{
    void eat(){
        System.out.println("Animal eats");
    }
}

class dog extends animal{
    void eat(){
        System.out.println("Dog eats");
    }
}

public class singleInherit {
    public static void main(String args[]){
        animal a = new dog();
        a.eat();
    }
}
