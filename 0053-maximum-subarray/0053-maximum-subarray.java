class Solution {
    public int maxSubArray(int[] ar) {
       int max=Integer.MIN_VALUE;
       int sum=0;
       for(int i=0;i<ar.length;i++)
       {
        sum=sum+ar[i];
        if(sum>max)
            {
                max=sum;
            }
        if(sum<0)
            sum=0;
       }
       return max;
    }
}