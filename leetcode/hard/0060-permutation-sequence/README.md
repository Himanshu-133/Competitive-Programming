# Q1. Permutation Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The set `[1, 2, 3,..., n]` contains a total of `n!` unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for `n = 3`:

- `"123"`
- `"132"`
- `"213"`
- `"231"`
- `"312"`
- `"321"`

Given `n` and `k`, return the `kth` permutation sequence.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, k = 3
Output: "213"

```

 **Example 2:** 

```
Input: n = 4, k = 9
Output: "2314"

```

 **Example 3:** 

```
Input: n = 3, k = 1
Output: "123"

```

 

 **Constraints:** 

- `1 <= n <= 9`
- `1 <= k <= n!`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 62.39%)  
**Memory:** 42.6 MB (beats 22.01%)  
**Submitted:** 2026-12-27T10:02:26.215Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)