import java.util.Scanner;

class ReverseArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array:");
        int size=sc.nextInt();
        System.out.println("Enter Array elements:");
        int arr[]=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Before:");
        for(int x:arr){
            
            System.out.println(x+" ");
        }
        int left=0; int right=size-1;
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        System.out.println("After:");
        for(int x:arr){
            System.out.println(x+" ");
        }

    }
}