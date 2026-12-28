public class ValidPalindrome {
    public static void main(String[] args) {
        String str="A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(str));
    }
    public static boolean isPalindrome(String str){
        str=str.toLowerCase();
        str=str.replaceAll("[^a-zA-Z0-9]", "");
        String a=new StringBuilder(str).reverse().toString();
        return str.equals(a);
    }
    
}
