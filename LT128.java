//Longest Consecutive Sequence
import java.util.*;


public class LT128 {
    public static int longestConsecutive(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        int count =1;
        int nextSearch;
        int result=0;
        for(int i: nums){
            seen.add(i);
        }
        System.out.println(seen);
        //System.out.println(seen);
        for(int i : seen){
            if(!seen.contains(i-1)){
                nextSearch=i+1;
                while(seen.contains(nextSearch)){
                    count++;
                    nextSearch++;
                    //System.out.println(nextSearch);
                }
                if(count>result){
                    result=count;
                }
                count=1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr={100,4,200,1,3,2};
        System.out.println(longestConsecutive(arr));
        //longestConsecutive(arr);
    }
}
