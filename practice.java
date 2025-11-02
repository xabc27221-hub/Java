import java.util.ArrayList;
import java.util.List;

public class practice {

    public static List<Integer> arrytolist(int [] nums){
        List<Integer> list = new ArrayList<>();
        for (int a : nums) { // : => represent for each
            list.add(a); 
        }
        return list; 
    }       
    public static void swap(int[] nums,int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public static void helper(List<List<Integer>> ans, int[] nums, int idx){
        if(idx == nums.length){
            ans.add(arrytolist(nums));
            return;
        }
        for(int i = idx; i<nums.length; i++){
            swap(nums,idx, i);
            helper(ans,nums,idx+1);
            swap(nums,idx,i);
        }
    }
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        helper(ans,nums, 0);
        return ans;
    }

    public static void main (String args[]){
       int [] nums = {1,2,3};
       
        System.out.println(permute(nums));
    }
}
 