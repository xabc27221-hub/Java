import java.util.*;

public class Recursion {

    public static int Powern ( int x, int n){
        if(n==0){
            return 1;
        }
        if (x ==0){
            return 0;
        }
        if( n%2 == 0){
            return Powern(x, n/2) * Powern(x, n/2);
            
        }else{
            return Powern(x, n/2) * Powern(x, n/2) * x;
        }
    }
    public static void main(String args[]) {
        int x =2;
        int n = 5;
        System.out.println(Powern(x, n));
    }
}