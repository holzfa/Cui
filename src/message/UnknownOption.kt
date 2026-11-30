package message

data class UnknownOption(val optionName: String): Mistake {
    override val text: String = "Unrecognized option: '$optionName'"
}
