# Second Largest Digit in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an alphanumeric string `s`, return *the **second largest** numerical digit that appears in* `s` *, or* `-1` *if it does not exist*.

An **alphanumeric** string is a string consisting of lowercase English letters and digits.

 

Original
Java
 **Example 1:** 

```
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

```

 **Example 2:** 

```
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second largest digit. 

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 11.80%)  
**Memory:** 43.6 MB (beats 9.35%)  
**Submitted:** 2027-01-02T15:17:50.618Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)