class Solution {
    public boolean isValid(String str) {
         Stack<Character> s=new Stack<>();
		
		char[] ch=str.toCharArray();
		
		for(char c:ch)
		{
			
			if(s.isEmpty())
			{
				s.push(c);
			}
			else if(c-s.peek()>=1 && c-s.peek()<=2)
			{
				System.out.println(s.pop());
			}
			else
				s.push(c);
		}

        if(s.isEmpty())
            return true;
        else
            return false;
    }
}