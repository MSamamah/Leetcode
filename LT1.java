import java.util.*;

public class LT1 {

    public static int[] twoSum(int[] nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        int diff;
        for (int i=0 ; i <  nums.length ; i++){
            diff = target - nums[i];
            if (map.containsKey(diff)){
                return new int[] {map.get(diff), i};
            }
            map.put(nums[i],i);

        }
        
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] arr = {3,3};
        int target = 6;

        System.out.println(Arrays.toString(twoSum(arr, target)));
    }
}
