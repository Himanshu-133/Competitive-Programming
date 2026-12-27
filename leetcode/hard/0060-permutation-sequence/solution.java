class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> num=new ArrayList<>();
        StringBuilder res=new StringBuilder();
        k=k-1;
        int fact=1;
        for(int i=1;i<n;i++){
            fact*=i;
            num.add(i);
        }
        num.add(n);
        for(int i=n-1;i>=0;i--){
            int idx=k/fact;
            res.append(num.get(idx));
            num.remove(idx);
            if(i>0){
                k%=fact;
                fact/=i;
            }
        }
        return res.toString();
    }
}