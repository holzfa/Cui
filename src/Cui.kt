import message.MalformedValue
import message.Mistake
import message.UnknownOption
import options.Command
import options.Flag
import options.Option
import options.OptionTree
import options.ValueFlag
import kotlin.system.exitProcess

class Cui(tree: OptionTree, val style: CuiStyle) {
    var cuiOptions = tree.options

    val commands get() = cuiOptions.filterIsInstance<Command>()
    val flags get() = cuiOptions.filterIsInstance<Flag>()
    val valueFlags get() = cuiOptions.filterIsInstance<ValueFlag>()


    fun run(args: Array<String>): CuiResult {
        val errors = mutableListOf<Mistake>()
        val options = mutableListOf<Option>()
        val values = mutableMapOf<Option, String>()
        val parameters = mutableListOf<String>()
        var pos = 0

        if (args.isEmpty()) {
            help() // Display a help message
            kill() // Kill the program
        }

        while (pos < args.size) {
            val arg = args[pos]

            when {
                // Parsing double dashes
                arg.startsWith("--") -> {
                    val flag = arg.substring(2)
                    val option = flags.firstOrNull { it.name == flag }
                    if (option != null) options.add(option)
                    else errors.add(UnknownOption(flag))
                }

                // Parsing single dashes
                arg.startsWith("-") -> {
                    val chars = arg.substring(1).toCharArray()
                    val flags = chars.map { c ->
                        val flag = flags.filter{ it.c != null }.firstOrNull{ it.c == c }
                        if (flag != null) flag
                        else {
                            errors.add(UnknownOption(c.toString()))
                            null
                        }
                    }.filterNotNull()
                    options.addAll(flags)
                }

                // Parsing value pairs
                arg.contains("=") -> {
                    val parts = arg.split("=")
                    if (parts.count() != 2) {
                        errors.add(MalformedValue(arg))
                        break
                    }

                    val flag = parts[0]
                    val option = valueFlags.firstOrNull { it.name == flag }
                    if (option != null) values[option] = parts[1]
                    else errors.add(UnknownOption(flag))
                }

                // Parsing commands("build") and parameters("test.file")
                else -> {
                    val option = commands.firstOrNull { it.name == arg }
                    if (option != null) {
                        options.add(option)
                        cuiOptions = option.subOptions
                    }
                    else parameters.add(arg)
                }
            }

            pos++
        }

        return CuiResult(errors, options, values, parameters)
    }

    fun help() {
        // ToDo: print whole help message
        println("Usage: ${style.programName} ${style.usageMessage}")
    }

    @Suppress("NOTHING_TO_INLINE")
    inline fun kill(): Nothing = exitProcess(0)
}