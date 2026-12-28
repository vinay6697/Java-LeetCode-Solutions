class Solution {
     public boolean isAnagram(String s, String t) {
     int[] count1=isFrequency(s);
		int[] count2=isFrequency(t);
		
		for(int i=0;i<count1.length;i++)
		{
			if(count1[i]!=count2[i])
				return false;
		}
		return true;
	}
	
	public static int[] isFrequency(String str)
	{
		int[] count=new int[128];
		char[] ch=str.toCharArray();
		
		for(int i=0;i<ch.length;i++)
		{
			count[ch[i]]++;
		}
		
		return count;
	}
}