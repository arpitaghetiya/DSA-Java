class Solution {
    public boolean checkPrime(int num) {
        if (num <= 1) {
            return false;
        }
        return helper(num, 2);
    }

    public boolean helper(int num, int i) {
        if (num % i == 0) {
            return false;
        }

        if (i == num - 1) {
            return true;
        }

        return helper(num, i + 1);
    }
}
/* 
class Solution {
    public boolean checkPrime(int num) {
        if(num<=1){
            return false;
        }
        for(int i=2; i<num; i++){
        if(num%i==0){
            return false;
        }
        }
        return true;
    }
}
    */