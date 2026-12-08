class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
    long [] prefix = new long[n+1];
       long [] suffix = new long[n+1];
       prefix[0]=0;
       suffix[n]=0;
       for(int i =0;i<n;i++)
       {
        prefix[i+1]= prefix[i] + nums[i];
       } 
       for(int i = n-1;i>=0;i--)
       {
        suffix[i]= suffix[i+1]+nums[i];
       }
       long minDiff =Long.MAX_VALUE;
       int ans=0;
       for(int i =0;i<n;i++)
       {
long leftAvg = prefix[i+1] / (i+1);
long rightAvg = (i == n-1) ? 0 : suffix[i+1] / (n-i-1);

          long diff = Math.abs(leftAvg - rightAvg);
             if(diff <minDiff)
                {
                 minDiff=diff;
                        ans=i;
       }
       }
return ans;
    }
}