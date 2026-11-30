package options

interface Command: Option {
    val subOptions: Set<Option>
}
