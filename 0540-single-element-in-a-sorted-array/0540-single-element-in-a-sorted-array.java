class Solution {
    public int singleNonDuplicate(int[] ar) {
        int unique=0;
		for(int n:ar)
		{
			unique^=n;
		}
		return unique;
    }
}