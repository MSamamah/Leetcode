import java.util.*;


public class LT242 {

    public static boolean func(String s1, String s2){
        HashMap<Character,Integer> seen1 = new HashMap<>();
        HashMap<Character,Integer> seen2 = new HashMap<>();

        for(char c : s1.toCharArray()){
            if(seen1.containsKey(c)){
                seen1.put(c, seen1.get(c) + 1);
            }
            else{
                seen1.put(c,1);
            }
        }

        for(char c2 : s2.toCharArray()){
            //System.out.print(c2);
            if(seen2.containsKey(c2)){
                seen2.put(c2, seen2.get(c2) + 1);
            }
            else{
                seen2.put(c2,1);
            }
        }
        //seen2.put('w',10);
        System.out.println(seen1);
        System.out.println(seen2);

        return seen1.equals(seen2);
    }

    public static void main(String[] args){
        String s1= "worldd";
        String s2="dlrdow";

        System.out.print(func(s1, s2));
    }
    
}
