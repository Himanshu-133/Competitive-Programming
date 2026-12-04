class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        char[] sb=s.toCharArray();
        for(int i=0;i<n;i++){
            if(sb[i]==sb[n-i-1]){
                return i;
            }
        }
        return -1;
    }
}