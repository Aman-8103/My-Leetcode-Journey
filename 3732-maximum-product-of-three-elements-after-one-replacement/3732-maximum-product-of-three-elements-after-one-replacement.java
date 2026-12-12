class Solution {
    public long maxProduct(int[] arr) {
        int n=arr.length;
        long lar=0;
        long sec=0;

        for(int i:arr){
            long val=Math.abs((long)i);
            if(val>lar){
                sec=lar;
                lar=val;
            }else if(val>sec){
                sec=val;
            }
        }
        return lar*sec*100000L;
    }
}