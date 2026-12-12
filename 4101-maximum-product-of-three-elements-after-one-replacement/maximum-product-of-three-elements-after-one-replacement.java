class Solution {
    public long maxProduct(int[] nums) {
        
        int a = 0;
        int m =0;
        int n=0;
        int b = 0;
        for(int i =0;i<nums.length;i++)
        {
            int c = Math.abs(nums[i]);
            if(c>=a)
            {
                b=a;
                n=m;
                a=c;
                m = i;
            }
            else if( c>b)
            {
                b=c;
                n=i;
            }
             
        }
        long prod1 =(long) nums[m] * nums[n] * -100000;
        long prod2 =(long) nums[m] *nums[n] * 100000;
        if(prod1 > prod2 )
        {
            return prod1;
        }
        else
        {
            return prod2;
        }


    }
}