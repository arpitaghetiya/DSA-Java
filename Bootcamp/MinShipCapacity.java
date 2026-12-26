public class MinShipCapacity {
    public static void main(String[] args) {
        int[] weights = {1,2,3,1,1};
        int days = 4;

        int low=0;
        int high=0;

        for(int w:weights){
            low=Math.max(w,low);
            high+=w;
        }

        while(low<high){
            int mid=low+(high-low)/2;
            int count=1;
            int sum=0;

            for(int w:weights){
                if(sum+w>mid){
                    count++;
                    sum=w;
                }else{
                    sum+=w;
                }
            }
            if(count<=days){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        System.out.println(low);}
}
