public class excep{
    public static void main(String[] args){
     try{
        int a[] = {10,20,30,40};
       /*try{
            int m = 10/0;
        }catch(Exception e1){
            System.out.println(e1);
        } */
        System.out.println(a[10]);
     } // catch(Exception e2){
       // System.out.println(e2);
     //}
     finally{
        System.out.println("End of the task");
     } 
    }
}