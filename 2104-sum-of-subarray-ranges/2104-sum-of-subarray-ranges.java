class Solution {
    public long subArrayRanges(int[] arr) {
        long sum=0;
        for(int i=0;i<arr.length;i++){
            int small=arr[i];
            int lar=arr[i];
            for(int j=i;j<arr.length;j++){
                if(arr[j]>lar) lar=arr[j];
                if(arr[j]<small) small=arr[j];
                sum+=lar-small;
            }
        }
        return sum;
        
    }
}