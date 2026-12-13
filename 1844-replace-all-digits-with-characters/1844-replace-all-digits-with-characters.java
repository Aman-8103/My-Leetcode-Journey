class Solution {
    public String replaceDigits(String str) {
        char[] s=str.toCharArray(); 
        int n=str.length();

        for(int i=1;i<n;i+=2){
            s[i]=(char)(s[i-1] + s[i]-'0');
        }
        return new String(s);
    }
}