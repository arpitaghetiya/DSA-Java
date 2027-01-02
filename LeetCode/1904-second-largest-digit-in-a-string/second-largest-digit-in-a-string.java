class Solution {
    public int secondHighest(String s) {
        String d=s.replaceAll("[^0-9]","");
        int arr[]=new int[d.length()];

        for(int i=0; i<d.length(); i++){
            arr[i]=d.charAt(i)-'0';
        }

        Arrays.sort(arr);
        for(int i=arr.length-1; i>0; i--){
            if(arr[i]>arr[i-1]){
                return arr[i-1];
            }

        }
        return -1;
    }
}