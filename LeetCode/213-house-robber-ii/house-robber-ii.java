class Solution {
    public int rob(int[] nums) {
        int n=nums.length;

        if(n==1){
            return nums[0];
        }

        int case1=robber(nums, 0,n-2);
        int case2=robber(nums, 1,n-1);
        return Math.max(case1, case2);
    }
        static int robber(int nums[], int s, int e){
            int n=e-s+1;
            int dp[]=new int[n];
            
            dp[0]=nums[s];
            if(n==1){
            return dp[0];
            }
            dp[1]=Math.max(nums[s], nums[s+1]);
            
            for(int i=2; i<n; i++){
            dp[i]=Math.max(nums[s+i]+dp[i-2],dp[i-1]);
            }
        
        return dp[n-1];
    
    }
}
