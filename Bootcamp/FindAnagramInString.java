import java.util.*;
public class FindAnagramInString {
    public static void main(String[] args) {
        String str="cbaebabacd";
        String pattern="abc";
        System.out.println(findAnagrams(str,pattern));
    }

    public static List<Integer> findAnagrams(String str, String pattern){
        List<Integer> result=new ArrayList<>();
        
        char[] pat=pattern.toCharArray();
        Arrays.sort(pat);

        for(int i=0; i<=str.length()-pattern.length(); i++){
            String sub=str.substring(i,i+pattern.length());
            char[] arr=sub.toCharArray();
            Arrays.sort(arr);
            if(Arrays.equals(pat,arr)){
                result.add(i);
            }
        }
        
        return result;
    }
}
