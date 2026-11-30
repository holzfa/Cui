import options.OptionTree
import kotlin.collections.setOf

val tree = OptionTree(setOf(
    BuildOption,
    RunOption
))

val cui = Cui(tree, CuiStyle("bloom"))

fun main() {
    val args = arrayOf(
        "build",
        "-v",
        "test.txt"
    )

    val result = cui.run(args)
}
