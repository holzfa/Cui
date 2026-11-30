import message.Mistake
import options.Option

data class CuiResult(
    val errors: List<Mistake>,
    val options: List<Option>,
    val values: Map<Option, String>,
    val parameters: List<String>
)