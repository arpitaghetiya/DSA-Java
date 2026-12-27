import java.util.*;
public class MoveZerosToBeginning {
    public static void main(String[] args) {
        int nums[]={0,1,0,3,12};
        moveZerosToBeginning(nums);
        System.out.println(Arrays.toString(nums));
    }
    public static void moveZerosToBeginning(int[] nums){
        int j=nums.length-1;
        for(int i=nums.length-1; i>=0; i--){
            if(nums[i]!=0){
                nums[j]=nums[i];
                j--;
            }
        }
        while(j>=0){
            nums[j]=0;
            j--;
        }
    }
}
