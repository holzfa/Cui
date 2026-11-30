package message

data class MalformedValue(val valueArg: String): Mistake {
    override val text: String = "Malformed value: '$valueArg'"
}
