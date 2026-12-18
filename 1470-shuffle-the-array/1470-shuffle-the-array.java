class Solution {
    public int[] shuffle(int[] nums, int n) {
         int[] ar=new int[nums.length];

        int i=0;
        int j=0;
        while(i<n)
        {
            ar[j++]=nums[i];
            ar[j++]=nums[i+n];
            i++;
        }
        return ar;
    }
}