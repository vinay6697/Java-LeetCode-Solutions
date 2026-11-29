class Solution {
   public int findGCD(int[] nums) {
        int large=nums[0];
        int small=nums[0];
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>large)
                large=nums[i];
            else if(nums[i]<small)
                small=nums[i];
        }
        int gcd=1;

       for(int i = small; i >= 1; i--) {
            if(small % i == 0 && large % i == 0) {
                return i;
            }
        }
        return gcd;
    }
}