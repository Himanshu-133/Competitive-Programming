# Q2. Pascal's Triangle

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer `numRows`.

Return the first `numRows` of **Pascal's triangle**.

In **Pascal's triangle**, each number is the sum of the two numbers directly above it and the first and last number on each row must be equal to 1, as shown below:

 

Original
Java
 **Example 1:** 

```
Input: numRows = 5
Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]

```

 **Example 2:** 

```
Input: numRows = 1
Output: [[1]]

```

 

 **Constraints:** 

- `1 <= numRows <= 30`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 97.90%)  
**Memory:** 42.8 MB (beats 83.24%)  
**Submitted:** 2026-12-27T10:02:42.165Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/pascals-triangle/)