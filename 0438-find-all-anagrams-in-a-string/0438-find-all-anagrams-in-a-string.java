class Solution {
    public List<Integer> findAnagrams(String s, String p) {
         List<Integer> list=new ArrayList<>();
        
        HashSet<String> hm=new HashSet<String>();
        char[] c=p.toCharArray();
        Arrays.sort(c);
        hm.add(new String(c));
        int n=p.length();

        for(int i=0;i<s.length()-n+1;i++)
        {
            String str=s.substring(i,i+n);
            char[] ch=str.toCharArray();
            
            Arrays.sort(ch);
            String sp=new String(ch);
            if(hm.contains(sp))
            {
            	list.add(i);
            }
        }
        return list;
    }
}