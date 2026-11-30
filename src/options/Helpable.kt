package options

import java.net.URL

interface Helpable {
    val description: String
    val link: URL?
        get() = null
}