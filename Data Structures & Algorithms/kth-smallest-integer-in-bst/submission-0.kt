/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun kthSmallest(root: TreeNode?, k: Int): Int {
        //trace -> put in the stack -> pop
        val stack  = ArrayDeque<TreeNode>()
        var current = root
        var remaining = k

        while (current != null || stack.isNotEmpty()){

            while(current != null){
                stack.push(current)
                current = current.left
            }

            current = stack.pop()
            remaining--

            if (remaining == 0){
                return current.`val`
            }

            current = current.right
        }
        return -1
    }
}
