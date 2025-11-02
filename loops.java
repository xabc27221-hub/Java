import java.util.*;

public class loops {
   public static void main(String args[]) {
      //for loop : for(initialisation; conditions; updation)
      //for(int i = 0; i<51; i++) {
      //System.out.print(i+" ");

      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      // table
      //for(int i=1; i<= 10; i++) {
       //  System.out.println(n * i) ;
      //}
      // sum of n natural no
      int sum =0;
       for(int i= 1; i<= n; i++){
         sum = sum + i;
      }
      System.out.println(sum);
     
      
      
      
   }
         
}
