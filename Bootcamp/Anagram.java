import java.util.*;
public class Anagram {
    public static void main(String[] args) {
        String str1="listen";
        String str2="silent";
        System.out.println(isAnagram(str1,str2));
    }
    //n^2
    // public static boolean isAnagram(String str1,String str2){
    //     for(int i=0; i<str1.length(); i++){
    //         for(int j=0; j<str2.length(); j++){
    //             if(str1.charAt(i)==str2.charAt(j)){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // }
    public static boolean isAnagram(String str1, String str2){
        char x[]=str1.toCharArray();
        char y[]=str2.toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        return Arrays.equals(x, y);
    }
}
