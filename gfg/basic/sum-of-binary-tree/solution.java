/* Definition for Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int val) {
        data = val;
        left = null;
        right = null;
    }
} */

class Solution {
    static int sumBT(Node root) {
        // code here
        if(root == null) return 0;
                int leftsize = sumBT(root.left);
                int rightsize = sumBT(root.right);
                return root.data+leftsize+rightsize;

    }
}