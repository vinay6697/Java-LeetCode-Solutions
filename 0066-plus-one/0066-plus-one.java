class Solution {
    public int[] plusOne(int[] digits) {
        return convertInteger(digits);
    }

    public static int[] convertInteger(int[] ar)
    {
        if(ar.length>50)
	    	{
                ar=new int[ar.length+1];
	    		ar[0]=1;
	    		for(int i=1;i<ar.length;i++)
	    		{
	    			ar[i]=0;
	    		}
	    		return ar;
	    	}
        if(ar.length>9 && ar[ar.length-1]==9)
	    	{
	    		int j=ar.length-1;
	    		
		    	while(ar[j]==9)
		    		j--;
		    	
		    	ar[j]=ar[j]+1;
		    	j++;
		    	while(j<ar.length)
		    	{
		    		ar[j]=0;
		    		j++;
		    	}
		    	return ar;
	    	}
        if(ar.length>9)
	    	{
	    		ar[ar.length-1]+=1;
	    		return ar;
	    	}
         int rev=0;
	        for(int i=0;i<ar.length;i++)
	        {
	            rev=rev*10+ar[i];
	        }
	        
	        int temp=rev+1;
	        rev=rev+1;
	        int count=0;

	        while(temp!=0)
	        {
	            temp/=10;
	            count++;
	        }
	        
	       
	        if(count>ar.length)
	        	ar=new int[ar.length+1];
	        
	        int n=ar.length-1;
		        while(rev!=0)
		        {
		            ar[n]=rev%10;
		            rev=rev/10;
		            n--;
		           
		        }
	        return ar;
    }
}