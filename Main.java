import java.util.Scanner;

interface Refundable{
    void processRefund();
}
interface Receipt{
    void generateReceipt();
}

abstract class Payment {
    int transactionId;
    double amount;
    Payment(int id,double amt){
        transactionId = id;
        amount = amt;
    }

    void displayDetails(){
        System.out.println("Transaction Id:"+transactionId+"\n Amount:"+amount);
    }

     abstract double calculateCharges();
}

class CreditCardPayment extends Payment implements Refundable,Receipt{
    CreditCardPayment(int t_id,double amt_id){
        super(t_id, amt_id);
    }
    double calculateCharges(){
        return amount * 0.02;
    }
    @Override
    public void processRefund(){
        System.out.println("Creditcard Refund processed");
    }
    @Override
    public void generateReceipt(){
        System.out.println("Credit card receippt generated.");
    }
}

class Upi_pay extends Payment implements Receipt{
    Upi_pay(int t_id,double amt){
        super(t_id,amt);
    }
    double calculateCharges(){
        return amount * 0.005;
    }
    @Override
    public void generateReceipt(){
        System.out.println("UPI receipt generated");
    }
}

class NetBanking extends Payment implements Refundable{
    NetBanking(int id,double amt){
        super(id, amt);
    }
    double calculateCharges(){
        return amount*0.01;
    }
    @Override
    public void processRefund(){
        System.out.println("NetBanking Refund processed");
    }
}


public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter credit card transaction id:");
        int id = sc.nextInt();
        System.out.println("Enter credit card amount:");
        double amt = sc.nextDouble();
        CreditCardPayment ccp = new CreditCardPayment(id, amt);
        ccp.displayDetails();
        System.out.println("Processing charges for credit card payment: " + ccp.calculateCharges());
        ccp.generateReceipt();
        ccp.processRefund();
        System.out.println("Credit card payment completed.");

        System.out.println("\n+++++++UPI Payment+++++++");
        System.out.println("Enter UPI transaction id:");
        int upi_id = sc.nextInt();
        System.out.println("Enter UPI amount:");
        double upi_amt = sc.nextDouble();
        Upi_pay upi = new Upi_pay(upi_id, upi_amt);
        upi.displayDetails();
        System.out.println("Processing charges for UPI payment: " + upi.calculateCharges());
        upi.generateReceipt();
        System.out.println("UPI payment completed.");

        //net banking payment
        System.out.println("\n+++++++Net Banking Payment+++++++");
        System.out.println("Enter Net Banking transaction id:");
        int nb_id = sc.nextInt();
        System.out.println("Enter Net Banking amount:");
        double nb_amt = sc.nextDouble();
        NetBanking nb = new NetBanking(nb_id, nb_amt);
        nb.displayDetails();
        System.out.println("Processing charges for Net Banking payment: " + nb.calculateCharges());
        nb.processRefund();
        System.out.println("Net Banking payment completed.");   

        sc.close();
    }
    
}
