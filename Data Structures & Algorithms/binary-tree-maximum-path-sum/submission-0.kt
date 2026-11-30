/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    var maxSum = Int.MIN_VALUE
    
    fun maxPathSum(root: TreeNode?): Int {
        heightGain(root)
        return maxSum
    }

    fun heightGain(node: TreeNode?): Int{
        if (node == null) return 0

        val leftGain = maxOf(0,heightGain(node.left))
        val rightGain = maxOf(0,heightGain(node.right))

        val currentPathSum = node.`val` + leftGain + rightGain

        maxSum = maxOf(maxSum,currentPathSum)

        return node.`val` + maxOf(leftGain,rightGain)

    }
}
