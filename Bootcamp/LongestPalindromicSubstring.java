public class LongestPalindromicSubstring {
    public static void main(String[] args){
        String s="babad";
        System.out.println(longestPalindrome(s));
    }
    public static String longestPalindrome(String s){
        for(int i=0; i<s.length(); i++){
            for(int j=s.length(); j>i; j--){
                String str=s.substring(i,j);
                String a=new StringBuilder(str).reverse().toString();
                if(str.equals(a)){
                    return str;
                }
            }
        }
        return "";
    }
}
