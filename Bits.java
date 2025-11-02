import java.util.*;


public class Bits{
    public static void main(String args[]){
        int n=5; //5 => 0101
        int pos = 1;
        
        // Get bit
        int bitmark = 1<<pos; //0001<<1 => 0010
        if( (bitmark & n) == 0) {  // 0010 & 0101 => 0000
            System.out.println("bit was zero");
        } else{
            System.out.println("bit was one");
        }


        //Set bit  0 => 1
        int newnumber = bitmark | n; // 0010 | 0101 => 0111 => 7
        System.out.println(newnumber);

        // clear  bit  1 => 0
        int notbitmark = ~bitmark; // ~(0010) => 1101
        int b = notbitmark&n; // 1101 & 0101 => 0101 =>5
        System.out.println(b);

        // update bits 1/0 => 0/1
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        if (x == 0) { // clear bit
            System.out.println( notbitmark & n);
        }
        if (x == 1) { // set bit
            System.out.println(bitmark | n);
        }
    

    }
}