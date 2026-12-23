data class TreeNode(var value : String){
    private val children = mutableListOf<TreeNode>()

    fun addChild(child : TreeNode){
        children.add(child)
    }

    fun getSize() : Int = children.size
}

fun main() {
    val root = TreeNode("Root")
    val child1 = TreeNode("Child 1")
    val child2 = TreeNode("Child 2")
    val grandChild1 = TreeNode("Grandchild 1")

    root.addChild(child1)
    root.addChild(child2)

    child1.addChild(grandChild1)

    println(root.getSize())
    println(child1.getSize())

    println(child2.getSize())
}