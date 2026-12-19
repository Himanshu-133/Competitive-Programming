class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        int n=words.length;
        String res="";
        while(i<n){
            res=res+words[i];
            if(res.equals(s)){
                return true;
            }
            i++;
        }
        return false;
    }
}