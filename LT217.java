import java.util.*;

public class LT217 {
    public static boolean func(int[] arr){
        HashSet<Integer> seen = new HashSet<>();

        for(int i : arr){
            if(seen.contains(i)){
                return true;
            }
            else{
                seen.add(i);
            }
        }
        return false;
    }
    
    public static void main(String[] args){
    int[] arr={1,2,3,4,5,3};
    System.out.println(func(arr));
    }
}
