# Toggle Light Bulbs

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array `bulbs` of integers between 1 and 100.

There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.

For each element `bulbs[i]` in the array `bulbs`:

- If the `bulbs[i]th` light bulb is currently off, switch it on.
- Otherwise, switch it off.

Return the list of integers denoting the light bulbs that are on in the end, **sorted** in **ascending** order. If no bulb is on, return an empty list.

 

 **Example 1:** 

 **Input:** bulbs = [10,30,20,10]

 **Output:** [20,30]

 **Explanation:** 

- The `bulbs[0] = 10th` light bulb is currently off. We switch it on.
- The `bulbs[1] = 30th` light bulb is currently off. We switch it on.
- The `bulbs[2] = 20th` light bulb is currently off. We switch it on.
- The `bulbs[3] = 10th` light bulb is currently on. We switch it off.
- In the end, the 20th and the 30th light bulbs are on.

 **Example 2:** 

 **Input:** bulbs = [100,100]

 **Output:** []

 **Explanation:** 

- The `bulbs[0] = 100th` light bulb is currently off. We switch it on.
- The `bulbs[1] = 100th` light bulb is currently on. We switch it off.
- In the end, no light bulb is on.

 

 **Constraints:** 

- `1 <= bulbs.length <= 100`
- `1 <= bulbs[i] <= 100`

## Solution

**Language:** Java  
**Runtime:** 10 ms (beats 8.55%)  
**Memory:** 46.2 MB (beats 75.22%)  
**Submitted:** 2026-12-26T18:24:22.312Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/toggle-light-bulbs/)