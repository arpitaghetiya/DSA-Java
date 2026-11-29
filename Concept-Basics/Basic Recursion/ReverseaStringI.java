class Solution {
    public ArrayList<Character> reverseString(ArrayList<Character> s) {
        int n=s.size();
        for(int i=0; i<s.size()/2; i++){
            Character temp=s.get(i);
            s.set(i, s.get(n-1-i));
            s.set(n-1-i,temp);
        }
        return s;
    }
}