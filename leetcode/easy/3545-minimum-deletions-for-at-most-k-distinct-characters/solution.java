class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        int distant=0;
        for(int f:freq){
            if(f<0){
                distant++;
            }
        }
        Arrays.sort(freq);
        int ans=0;
        for(int f:freq){
            if(distant<=f){
                break;
            }
            if(f>0){
                ans+=f;
                distant--;
            }
        }
        return ans;
    }
}