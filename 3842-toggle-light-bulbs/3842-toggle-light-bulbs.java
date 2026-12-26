class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        boolean[] hash=new boolean[101];
        for(int i=0;i<n;i++){
            int b=bulbs.get(i);
            hash[b]=!hash[b];
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=1;i<101;i++){
            if(hash[i]) ans.add(i);
        }
        return ans;
    }
}