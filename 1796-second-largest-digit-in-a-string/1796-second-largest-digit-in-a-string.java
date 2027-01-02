class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int lar=-1;
        int sec=-1;
        for(char c:s.toCharArray()){
            int ch=(int) c-'0';
            if(ch>=0 && ch<10){
                if(ch>lar){
                    sec=lar;
                    lar=ch;
                }else if(ch>sec && ch<lar){
                    sec=ch;
                }
            }
        }
        return sec;
    }
}