import java.util.Scanner;

class UserDefinedException extends Exception{

    public UserDefinedException(String msg){
        super(msg);
    }
}

public class ExceptionEx {
    public static void main(String[] args) {
        int m;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks:");
         m = sc.nextInt();

        try{
            if(m>100){
                 throw new UserDefinedException("Entered Mark is greater than 100");
            }else{
                System.out.println("marks:"+m);
            }
        } catch(UserDefinedException e){
            System.out.println(e.getMessage());
        }
    }
}
