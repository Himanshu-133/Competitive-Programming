class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> sb=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                sb.add(ch-'0');
            }
        }
        int l=-1,a=-1;
        for(int i=0;i<sb.size();i++){
            int curr=sb.get(i);
            if(curr>l){
                a=l;
                l=curr;
            }else if(l>curr && a<curr){
                a=curr;
            }
        }
        //if(l==a){
        //    return -1;
        //}
        return a;
    }
}