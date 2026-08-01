import java.util.*;

public class LT49 {
    public static List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for(String word: strs){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String SortedWord = new String(chars);
            if(!map.containsKey(SortedWord)){
                map.put(SortedWord, new ArrayList<>());
            }
            map.get(SortedWord).add(word);
        }
        return new ArrayList<> (map.values());
        
    }


    public static void main(String[] args) {
        String[] strs = { "eat" , "tea", "tan", "ate" ,"nat" , "bat" };
        System.err.println(groupAnagrams(strs));

    }
}
