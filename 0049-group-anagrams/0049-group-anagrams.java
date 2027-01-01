class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm=new HashMap<>();
		for(String s:strs)
		{
			char[] ch=s.toCharArray();
			Arrays.sort(ch);
			
			String word=new String(ch);
			
			hm.putIfAbsent(word, new ArrayList<>());
            hm.get(word).add(s);
		}
		return new ArrayList<>(hm.values());
    }
}