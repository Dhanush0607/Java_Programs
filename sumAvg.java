import java.util.Scanner;
public class sumAvg {
    public static void main(String[] args) {
        int i,n,sum = 0;
        double avg = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        n = sc.nextInt();
        int []a = new int[n];
        System.out.println("Enter the array elements:");
        for( i = 0; i<n;i++){
            a[i] = sc.nextInt();
        }

        System.out.println("Array elements:");
        for(i = 0;i<n;i++){
            System.out.println(a[i]);
        }
        for(i = 0;i<n;i++){
            sum += a[i];
        }
        avg = sum/2;

        System.out.println("Sum of elements in array:"+sum+"\nAverage:"+avg);
        sc.close();
    }
}
