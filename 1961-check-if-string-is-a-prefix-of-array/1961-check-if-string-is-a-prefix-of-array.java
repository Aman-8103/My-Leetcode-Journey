class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String s2="";
        for(String i:words){
            s2=s2.concat(i);
            if(s2.equals(s)) return true;
            if(s2.length()>s.length()) return false;
        }
        return false;
    }
}