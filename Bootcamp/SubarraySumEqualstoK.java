import java.util.Scanner;
public class SubarraySumEqualstoK {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter size of array:");
        int size=sc.nextInt();

        System.out.println("Enter Array elements:");
        int arr[]=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter k value:");
        int k=sc.nextInt();

        int count=0;
        for(int i=0; i<size; i++){
            int sum=0;
            for(int j=i; j<size; j++){
                sum+=arr[j];
                if(sum==k){
                    System.out.println("Subarray found from index "+i+" to "+j);
                    count++;
                }
            }
        }
        System.out.println("Total subarrays found: "+count);
}
}
