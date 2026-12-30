class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>sb=new HashMap<>();
        for(String a: arr){
            sb.put(a,sb.getOrDefault(a,0)+1);
        }
        for (String s : arr){
            if (sb.get(s)==1){
                k--;
                if(k==0){
                    return s;
                }
            }
        }
        return "";
    }
}