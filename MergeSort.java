public class MergeSort {
    public static void conquer(int arr[],int startidx, int mididx, int endidx){
        int merged[] = new int[endidx-startidx+1];

        int idx1 = startidx;
        int idx2 = mididx+1;
        int x =0;

        while (idx1 <= mididx && idx2 <= endidx) {
            if(arr[idx1] <= arr[idx2]){
                merged[x++] = arr[idx1++];
            } else{
                merged[x++] = arr[idx2++];
            }
        }

        while(idx1 <= mididx) {
            merged[x++] = arr[idx1++];
        }

        while(idx2 <= endidx) {
            merged[x++] = arr[idx2++];
        }

        for(int i=0 , j=startidx; i< merged.length;i++, j++){
            arr[j] = merged[i];
        }
    }
    public static void divide(int arr[], int startidx, int endidx){
        if(startidx>= endidx){
            return ;
        }
        int mididx= startidx + (endidx-startidx)/2;
        divide(arr, startidx, mididx);
        divide(arr, mididx+1, endidx);
        conquer(arr,startidx,mididx,endidx);
    }

    public static void main (String args[]){
        int arr[] ={3,5,2,9,8,4};
        int n = arr.length; 

        divide(arr, 0, n-1);

        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}