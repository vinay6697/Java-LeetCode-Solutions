class Solution {
    public int findPairs(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i:nums)
            hm.put(i,hm.getOrDefault(i,0)+1);

        int count=0;
        for(int i:hm.keySet())
        {
            int diff=i-k;
            if(k==0)
            {
                if(hm.get(i)>=2)
                    count++;
            }
            else
            {
                if(hm.containsKey(diff))
                    count++;
            }
        }
        return count;
    }
}