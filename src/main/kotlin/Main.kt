@DslMarker
annotation class TreeNodeDslMarker

data class TreeNode(var value : String = ""){
    val children  = mutableListOf<TreeNode>()

    fun addChild(child : TreeNode){
        children.add(child)
    }
}


@TreeNodeDslMarker
class TreeNodeBuilder(
    private val node : TreeNode = TreeNode(),
){
    fun value (value: String){
        node.value = value
    }

    fun child(block : TreeNodeBuilder.()-> Unit){
        val childNode = TreeNode()
        val childBuilder = TreeNodeBuilder(childNode)
        childBuilder.block()
        node.addChild(childNode)
    }

    fun build() : TreeNode = node

}


fun buildTree(block: TreeNodeBuilder.() -> Unit) : TreeNode{
    return TreeNodeBuilder().apply(block).build()
}


fun main() {
    val tree = buildTree {
        value("Root")
        child {
            value("Child 1")
            child {
                value("GrandChild 1.1")
            }
            child {
                value("GrandChild 1.2")
            }
        }
        child {
            value("Child 2")
            child {
                value("GrandChild 2.1")
            }
        }
    }


    printTree(tree)

}

fun printTree(node : TreeNode, level : Int = 0){
    val indentation = " ".repeat(level)
    println("$indentation${node.value}")
    for (child in node.children){
        printTree(child, level + 1)
    }
}