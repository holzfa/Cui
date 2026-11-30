import options.Command
import options.Flag
import options.Option

object BuildOption: Command {
    override val name: String = "build"
    override val description: String = "builds the specified files into an executable"
    override val subOptions: Set<Option> = setOf(VerboseOption)
}

object VerboseOption: Flag {
    override val c: Char = 'v'
    override val name: String = "verbose"
    override val description: String = "builds the specified files into an executable"
}

object RunOption: Command {
    override val name: String = "run"
    override val description: String = "runs the specified project"
    override val subOptions: Set<Option> = setOf(VerboseOption)
}