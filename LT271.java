//String Encode and Decode

import java.util.*;

public class LT271 {
    
    public static String encode(List<String> strs){
        StringBuilder NS = new StringBuilder();

        for(String word: strs){
            NS.append(word.length()).append("#").append(word);
        }
        return NS.toString();
    }

    public static List<String> decode(String strs){
        char[] ch = strs.toCharArray();
        int i =0;
        ArrayList<String> list = new ArrayList<>();
        int len=0;
        for(i=0;i<strs.length();i++){
            if(ch[i]=='#'){
                list.add(strs.substring(i+1,i+len+1));
                i=i+len;
                len=0;
            }
            else{
                //count.append(ch);
                len=len*10 + (ch[i] - '0');
            }
        }
        return list;
    }


    public static void main(String[] args) {
        ArrayList<String> strs = new ArrayList<>();
        String EW;

        strs.add("Hello");
        strs.add("world");
        EW = encode(strs);
         System.out.println(EW);
         System.out.println(decode(EW)); 
    }
}
