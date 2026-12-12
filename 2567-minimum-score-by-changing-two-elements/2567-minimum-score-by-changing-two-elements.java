class Solution {
    public int minimizeSum(int[] nums) {
         Arrays.sort(nums);

        int n=nums.length;
        int dif1=nums[n-1]-nums[2];
        int dif2=nums[n-2]-nums[1];
        int dif3=nums[n-3]-nums[0];
        return Math.min(dif1,Math.min(dif2,dif3));
    }
}