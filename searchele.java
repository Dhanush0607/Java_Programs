import java.util.Scanner;
public class searchele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n,key,found=0,position=-1;
        System.out.println("Enter the array size:");
        n = sc.nextInt();
       
        int []a = new  int[n];
        System.out.println("Enter the array elements:");
        for(i = 0;i < n;i++){
            a[i] = sc.nextInt();
        }

        System.out.println("Array elements:");
        for(i = 0; i<n;i++){
            System.out.println(a[i]);
        }

        System.out.println("Enter the search element:");
        key = sc.nextInt();

        for(i = 0; i<n;i++){
            if(a[i] == key){
                found = 1;
                position = i;
                break;
            }
        }

       /* //binery search
        int low = 0, high = n - 1, mid;
        while(low <= high){
            mid = low + (high - low) / 2;
            if(a[mid] == key){
                found = 1;
                position = mid;
                break;
            }else if(key < a[mid]){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }*/


        if(found == 0){
            System.out.println("Not found");
        }else{
            System.out.printf("%d found at position %d",key,position+1);
        }
        sc.close();
    }
}
