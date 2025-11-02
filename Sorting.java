public class Sorting{
    public static void PrintArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        return;

    }
    public static void main(String args[]){
        int arr[] = {6,3,9,5,2,8};

        //bubble sort   (take first idx compare with nxt idx. greater will go backward)
        for(int i =0; i<arr.length-1; i++){
            for(int j =0; j<arr.length-1-i;j++){
                if( arr[j]> arr[j+1]){
                    //swap
                    int tem = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= tem;  
                }
                
            }

        }

        //selection sort   (take first idx as smallest comp with nxt idx if lesser swap with first idx)
        for(int i =0; i<arr.length-1; i++){
            int smallest =i;
            for( int j =i+1; j<arr.length;j++){
                if(arr[smallest]>arr[j]){
                    smallest =j;
                }
            }
            //swap
            int tem = arr[smallest];
            arr[smallest]=  arr[i];
            arr[i]= tem;

        } 
        
        PrintArray(arr);
    }
}