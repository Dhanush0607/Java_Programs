import java.util.Scanner;
public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n,largest = 0;
        System.out.println("Enter the array size:");
        n = sc.nextInt();
        int []a = new int[n];
        System.out.println("Enter the array elements:");
        for(i = 0;i<n;i++){
            a[i] = sc.nextInt();
        }
        System.out.println("The array elements:");
        for(i = 0;i<n;i++){
            System.out.println(a[i]);
        }

        for(i = 0;i<n-1;i++){
            if(a[i]>a[i+1]){
                largest = a[i];
            }else{
                largest = a[i+1];
            }
        }
        System.out.println("largest Element:"+largest);
        sc.close();

    }
}
