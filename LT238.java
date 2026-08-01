import java.util.Arrays;

public class LT238 {
    public static int[] productExceptSelf(int[] nums) {
        int left=1;
        int right=1;
        int[] leftA = new int[nums.length];
        int[] rightA = new int[nums.length];
        int[] ans = new int[nums.length];
        int i, j ; 

        for(i=0 , j=nums.length-1 ; i < nums.length ; i++,j--){
            leftA[i]=left;
            left=left*nums[i];

            rightA[j]=right;
            right=right*nums[j];

        }
        for(i=0;i<nums.length;i++){
            ans[i]=leftA[i] * rightA[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        System.out.println(Arrays.toString(productExceptSelf(nums)));
    }
}
