import java.util.*;;
public class oddeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n,oddCount = 0,evenCount = 0;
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

        for(i = 0;i<n;i++){
            if(a[i] % 2 == 0){
                evenCount+=1;
            }else{
                oddCount+=1;
            }
        }
        System.out.println("Even Numebers:"+evenCount+"\nODD count:"+oddCount);
        sc.close();
    }
}
