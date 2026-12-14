# Max and Min in Binary Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the root of a Binary Tree, find the maximum and minimum element present in the tree.

 **Examples:** 

```
Input: root[] = [2, 7, 5, N, 6, N, 9, 1, 11, 4]
 
Output: 11 1
Explanation: The maximum and minimum element in this binary tree is 11 and 1 respectively.
```

```
Input: root[] = [6, 5, 8, 2]

Output: 8 2
Explanation: The maximum and minimum element in this binary tree is 8 and 2 respectively.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T05:59:51.153Z  

```java
/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}*/

class Solution {
    public static int findMax(Node root) {
        if(root == null) return Integer.MIN_VALUE;
        return Math.max(root.data , Math.max(findMax(root.left),findMax(root.right)));

        
    }

    public static int findMin(Node root) {
        if(root == null) return Integer.MAX_VALUE;
        return Math.min(root.data , Math.min(findMin(root.left),findMin(root.right)));

    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-and-min-element-in-binary-tree/1)