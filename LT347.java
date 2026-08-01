
import java.util.*;

public class LT347 {
    public static int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();


        for(int i = 0 ; i<nums.length; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i] , map.get(nums[i]) + 1);
            }
            else{
                map.put(nums[i], 1);
            }
        }
        
        //HashMap + SOrted Array 
        // ArrayList<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
        // list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        // // Step 4: Store first k keys
        // int[] ans = new int[k];

        // for (int i = 0; i < k; i++) {
        //     ans[i] = list.get(i).getKey();
        // }



        //HashMap + Priority Queue


        PriorityQueue<Map.Entry<Integer,Integer>> queue = new PriorityQueue<>(
            (a,b)->Integer.compare(a.getValue(), b.getValue())
        );

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            queue.offer(entry);

            if (queue.size() > k) {
                queue.poll();   // Remove the smallest frequency
            }
        }
        int[] ans = new int[k];

        for(int i=0 ; i<k ; i++){
            ans[i] = queue.poll().getKey();
        }

        return ans ;



    }


    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,2,2,3};
        //System.out.println(topKFrequent(nums, 2));
        System.out.println(Arrays.toString(topKFrequent(nums, 2)));
    }
}
