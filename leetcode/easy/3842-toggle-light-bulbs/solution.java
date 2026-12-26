class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> sb=new ArrayList<>();
        if(bulbs==null && bulbs.isEmpty()){
            return sb;
        }
        Collections.sort(bulbs);
        Stack<Integer> ab=new Stack<>();
        for(int bulb:bulbs){
            if(!ab.isEmpty() && bulb==ab.peek()){
                ab.pop();
            }else{
                ab.push(bulb);
            }
        }
        while(!ab.isEmpty()){
            sb.add(ab.pop());
        }
        Collections.reverse(sb);
        return sb;
    }
}