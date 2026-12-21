class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] br=new int[nums1.length];
        for(int i=0;i<br.length;i++)
        {
            br[i]=nums1[i];
        }
        //int[] ar=new int[m+n];
        int i=0;// br
        int j=0;//nums2
        int k=0;//nums1
        while(k<br.length)
        {
            if(i<m && j<nums2.length)
            {
                if(br[i]<nums2[j])
                    nums1[k++]=br[i++];
                else
                    nums1[k++]=nums2[j++];
            }
            else if(i<m)
            {
                nums1[k++]=br[i++];
            }
            else if(j<nums2.length)
            {
                nums1[k++]=nums2[j++];
            }
        }
    }
}