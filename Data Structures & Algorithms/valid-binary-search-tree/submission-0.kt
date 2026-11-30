/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isValidBST(root: TreeNode?): Boolean {
        return validate(root, null,null)
    }

    fun validate(node: TreeNode?, min: Int?, max: Int?): Boolean{
        // Base case: an empty tree/subtree is a valid BST
        if (node == null) return true

// Check if the current node violates the min/max constraints
        if (min != null && node.`val` <= min) return false
        if (max != null && node.`val` >= max) return false


// Recursively validate left subtree (values must be less than current node)
        // and right subtree (values must be greater than current node)
        // Note: Using Long or nullable types helps handle boundary edge cases with Int.MIN_VALUE/Int.MAX_VALUE
        return validate(node.left, min, node.`val`) && validate(node.right,node.`val`,max)
    }
}
