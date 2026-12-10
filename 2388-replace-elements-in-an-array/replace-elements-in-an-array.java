class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
     int n = nums.length;
     HashMap<Integer,Integer> map = new HashMap<>();
     for(int i =0;i<n;i++)
     {
        map.put(nums[i],i);
     }   
     for(int [] op : operations)
     {
        if(map.containsKey(op[0]))
        {
            int indx=map.get(op[0]);
            nums[indx]=op[1];
            map.remove(op[0]);
            map.put(nums[indx],indx);
        }
     }
     return nums;
    }
}