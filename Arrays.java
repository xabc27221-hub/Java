import java.util.*;


public class Arrays {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int numbers[] = new int[size]; //array


        for(int i=0;i<size; i++){
            numbers[i]= sc.nextInt();
        }

        
        
        //int max= Integer.MIN_VALUE;
       // int min = Integer.MAX_VALUE;

       // for(int i=0; i<numbers.length; i++){
           // if( numbers[i]< min) {
           //     min = numbers[i];
            //} 
          // if( numbers[i]> max) {
            //    max = numbers[i];
            //}
       // }        
        //System.out.println("the smallest integer is " +  min);        
       // System.out.println("the largest integer is " +  max);

        boolean isascending = true;

        for(int i=0; i< numbers.length -1; i++) {
          if (numbers[i] > numbers[i+1]){
            isascending = false;
        }
       }
       if(isascending){
        System.out.println("the array is sorted in ascending order");
       } else  {
        System.out.println("the array is not sorted in ascending order");
       } 

    }
    
}