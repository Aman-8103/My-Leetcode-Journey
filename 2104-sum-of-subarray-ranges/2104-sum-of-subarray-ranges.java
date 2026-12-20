class Solution {
    public long subArrayRanges(int[] arr) {
        int n=arr.length;
        long sum=0;
        for(int i=0;i<n;i++){
            int small=arr[i];
            int lar=arr[i];
            for(int j=i;j<n;j++){
                if(arr[j]>lar) lar=arr[j];
                if(arr[j]<small) small=arr[j];
                sum+=(long)lar-small;
            }
        }
        return sum;
        
    }
}