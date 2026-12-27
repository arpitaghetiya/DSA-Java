public class ReverseString {
    public static void main(String[] args) {
        String str="Hello, World!";
        reverseString(str);
    }
    public static void reverseString(String str){
        char arr[]=new char[str.length()];

            for(int i=0; i<str.length(); i++){
                arr[i]=str.charAt(i);
            }
                int left=0;
                int right=arr.length-1;
            while(left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            right--;
            left++;
            }
            System.out.println(arr);
        }
}
