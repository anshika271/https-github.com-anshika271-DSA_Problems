class Solution {
    public int[] productExceptSelf(int[] nums) {
       int[]arr=new int[nums.length];
       arr[0]=1;
       for(int i=1;i<nums.length;i++){
        arr[i]=arr[i-1]*nums[i-1];
       }

        for(int i=0;i<nums.length;i++){
            System.out.println(arr[i]);
        }


       int[]prr=new int[nums.length];
       prr[nums.length-1]=1;
        for(int i=nums.length-2;i>=0;i--){
            prr[i]=prr[i+1]*nums[i+1];
        }

        int[]ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=arr[i]*prr[i];
        }
           return ans;
    }
}