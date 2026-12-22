class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        while(left<right)
        {
        	char l=s.charAt(left);
        	char r=s.charAt(right);
        	
        	if(!(l>='A' && l<='Z' || l>='a' && l<='z' || l>='0' && l<='9'))
        		left++;
        	else if(!(r>='A' && r<='Z' || r>='a' && r<='z' || r>='0' && r<='9'))
        		right--;
        	else
        	{
        		if(l>='A' && l<='Z')
        			l=(char)(l+32);
        		
        		if(r>='A' && r<='Z')
        			r=(char)(r+32);
        		
        		if(l!=r)
        			return false;
        		left++;
            	right--;
        	}
        	
        }
        return true;
    }
}