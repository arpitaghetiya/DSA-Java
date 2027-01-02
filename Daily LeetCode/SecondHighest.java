public class SecondHighest{
    public static void main(String args[]){
        String s = "dfa12321afd";
        System.out.println(secondHighest(s));
    }
    public static int secondHighest(String s){
        int largest=-1;
        int secondLargest=-1;

        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);

            if(Character.isDigit(ch)){
                int digit=ch-'0';

                if(digit>largest){
                    secondLargest=largest;
                    largest=digit;
                }
                else if(digit<largest && digit>secondLargest){
                    secondLargest=digit;
                }
        }
    }
    return secondLargest;
}
}