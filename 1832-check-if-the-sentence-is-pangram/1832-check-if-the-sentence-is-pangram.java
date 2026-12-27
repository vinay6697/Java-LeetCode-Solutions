class Solution {
    public boolean checkIfPangram(String sentence) {
        // int[] count=new int[26];
       
        // for(char c:sentence.toCharArray())
        // {
        //     count[c-'a']++;
        // }
        // for(int i=0;i<26;i++)
        // {
        //     if(count[i]==0)
        //         return false;
        // }
        // return true;

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (sentence.indexOf(ch) == -1) {
                return false;
            }
        }
        return true;
    }
}