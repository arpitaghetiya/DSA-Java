public class HappyNum {
    public static void main(String[] args) {
        HappyNum happyNum = new HappyNum();
        int number = 2;

        boolean result = happyNum.isHappy(number);
        // System.out.println(number + " is a happy number: " + result);
    }

    public boolean isHappy(int n) {
        while (n != 1 && n != 4) {
            int sum = 0;

            while (n > 0) {
                int digit = n % 10;
                sum = sum + digit * digit;
                n = n / 10;
            }

            n = sum;
        }

        return n == 1;
    }
}