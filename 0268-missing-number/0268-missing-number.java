class Solution {
    public int missingNumber(int[] arr) {
        int n=arr.length;
        int sum=0;
        for(int i:arr) sum+=i;
        return (n*(n+1)/2)-sum;
    }
}