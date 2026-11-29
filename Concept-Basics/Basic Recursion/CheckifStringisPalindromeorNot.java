class Solution {   
    public boolean palindromeCheck(String s) {
        String org=s;
        StringBuilder sb=new StringBuilder(s);
        sb.reverse();
        if(org.equals(sb.toString())){
            return true;
        }
        return false;
    }
}