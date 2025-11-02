import java.util.*;


public class function {
    public static void CheckPrime(int n){
        int a= n%(n/2);
        if(a>0) {
         System.out.print("it is prime");
        } else{
         System.out.print("it is not prime");
        }
       
        return;
    }
    
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
       
        CheckPrime(n);
    }
}