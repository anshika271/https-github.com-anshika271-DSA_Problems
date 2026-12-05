class Solution {
    public static int fun(int n, int count){
     if(n==0){
        return  count;
     }
     int rem=n%2;
     if(rem==1){
        count=count+1;
     }
     return fun(n/2, count);
    }
    public int[] countBits(int n) {
       int[]ans=new int[n+1];
       for(int i=0;i<=n;i++){
         ans[i]=fun(i,0);
       }
       return ans; 
    }
}