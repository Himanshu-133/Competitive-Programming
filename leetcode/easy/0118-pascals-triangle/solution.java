class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> sb=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer> ab=new ArrayList<>();
            ab.add(1);
            for(int j=1;j<i;j++){
                ab.add(sb.get(i-1).get(j-1)+sb.get(i-1).get(j));
            }
            if(i>0){
                ab.add(1);
            }
            sb.add(ab);
        }
        return sb;
    }
}