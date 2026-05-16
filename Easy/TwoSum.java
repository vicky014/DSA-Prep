import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer,Integer> processedNum = new HashMap<>();
        for(int i=0; i< nums.length ; i++ ){

            int rem = target- nums[i];
            if(processedNum.containsKey(rem)){
                return new int[] {processedNum.get(rem), i};
            }
            processedNum.put(nums[i],i);
           
        }
        return new int[]{};
    }
}