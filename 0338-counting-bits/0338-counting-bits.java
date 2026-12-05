class Solution {
  
    public static int fun(int n, int count,int[]dp){
     if(n==0){
        return 0;
     }
     if(dp[n]!=-1){
         return dp[n];
     }
     int rem=n%2;
    dp[n]=fun(n/2,count, dp)+rem;
    return dp[n];
    }
    public int[] countBits(int n) {
        int[]dp=new int[n+1];
        Arrays.fill(dp,-1);
       int[]ans=new int[n+1];
       for(int i=0;i<=n;i++){
         ans[i]=fun(i,0, dp);
       }
       return ans; 
    }
}