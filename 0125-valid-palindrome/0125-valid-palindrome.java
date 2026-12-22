class Solution {
    public boolean isPalindrome(String s) {
      s=s.replaceAll("[^A-Za-z0-9]", "");
        s=s.toLowerCase();
        String str=new StringBuffer(s).reverse().toString();
        return str.equals(s);  
    }
}