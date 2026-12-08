class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans=0;
        int j=nums.length;
        if(j==1) return 0;
         long[] prel=new long[j];
        long[] prer=new long [j];
        prel[0]=nums[0];
        int min=Integer.MAX_VALUE;
        for(int i=1;i<j;i++) prel[i]=prel[i-1]+nums[i];
        prer[j-1]=nums[j-1];
        for(int i=j-2;i>=0;i--) prer[i]=prer[i+1]+nums[i];
        for(int i=0;i<nums.length;i++){
            long l=prel[i]/(i+1);
            long r=0;
            if(i != j-1)
             r=(prer[i]-nums[i])/(j-i-1);
            int diff=(int)Math.abs(l-r);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
         
            
            

              return ans;
    }
}