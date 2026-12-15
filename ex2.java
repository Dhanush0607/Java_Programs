import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        int n,i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        n = sc.nextInt();
        int [] a = new int[n];
        System.out.println("Enter the elements:");
        for(i = 0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int h=a[0],l=a[0];
        for(i=1;i<=n-1;i++){
            if(h<a[i]){
                h=a[i];
            }
            if(l>a[i]){
                l=a[i];
            }
        }
        System.out.println("Lowest:" + l);
        System.out.println("Highest:" + h);
        sc.close();

    }
}
