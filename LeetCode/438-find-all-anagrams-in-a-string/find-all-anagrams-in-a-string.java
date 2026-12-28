class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result=new ArrayList<>();

        char[] pat=p.toCharArray();
        Arrays.sort(pat);

        for(int i=0; i<=s.length()-p.length(); i++){
            String sub=s.substring(i,i+p.length());
            char[] arr=sub.toCharArray();
            Arrays.sort(arr);
            if(Arrays.equals(pat,arr)){
                result.add(i);
            }
        }
        
        return result;
    }
}