import java.util.*;

public class TwoDArrays{
    public static void main(String args[]) {
        // SPIRAL ORDER::
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        

        int arr[][]= new int [a][b];
        System.out.println("enter elements");

        for(int i =0; i<a; i++){
            for(int j =0; j<b; j++){
                arr[i][j]= sc.nextInt();
            }
        }

        System.out.println("the spiral order of matrix is given by");
        int strow= 0;
        int edrow = a-1;
        int stcol = 0;
        int edcol = b-1;

        while(strow<=edrow && stcol<= edcol){
            for(int col=stcol; col<=edcol; col++){
                System.out.print(arr[strow][col]+" ");
            }
            strow++;

            for(int row=strow; row<=edrow; row++){
                System.out.print(arr[row][edcol]+" ");
            }
            edcol--;

            for(int col=edcol; col>=stcol; col--){
                System.out.print(arr[edrow][col]+" ");
            }
            edrow--;

            for(int row=edrow; row>=strow; row--){
                System.out.print(arr[row][stcol]+" ");
            }
            stcol++;
            
        }

    }
}