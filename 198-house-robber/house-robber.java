class Solution {
   
    public int rob(int[] nums) {

        //tabulation technique tc=n,sc=n;

        
        int n=nums.length;
        int dp[]=new int[n+1];

        Arrays.fill(dp,-1);

        dp[0]=nums[0];

        for(int i=1;i<n;i++){

            int take=nums[i];

            if(i>1) take+=dp[i-2];

          int  nottake = 0+dp[i-1];
          dp[i]=Math.max(take,nottake);

        }
        return dp[n-1];
        
    }
}

//recursion
 /**
  int f(int ind,int[] nums){

        if(ind==0) return nums[ind];
        if(ind<0) return 0;


        int pick=nums[ind]+f(ind-2,nums);
        int notpick = 0+f(ind-1,nums);

        return Math.max(pick,notpick);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        return f(n-1,nums);
        
    }

//memorisation 
 int f(int ind,int[] nums,int[] dp){

        if(ind==0) return nums[ind];
        if(ind<0) return 0;

        if(dp[ind]!=-1) return dp[ind];



        int pick=nums[ind]+f(ind-2,nums,dp);
        int notpick = 0+f(ind-1,nums,dp);

        return dp[ind]= Math.max(pick,notpick);
    }
    public int rob(int[] nums) {

        
        int n=nums.length;
        int dp[]=new int[n+1];

        Arrays.fill(dp,-1);

        return f(n-1,nums,dp);
        
    }





 */