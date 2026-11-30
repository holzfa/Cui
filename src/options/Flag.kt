package options

interface Flag: Option {
    val c: Char? get() = null
}
