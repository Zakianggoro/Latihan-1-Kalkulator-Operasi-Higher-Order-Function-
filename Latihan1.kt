data class Contoh(
    val a: Int,
    val b: Int,
    val operasi: (Int, Int) -> Int,
    val simbol: String
)

fun fungsiKalkulator(a: Int, b: Int, fungsi: (Int, Int) -> Int): Int {
    return fungsi(a, b)
}

fun main() {

    val add: (Int, Int) -> Int = { x, y -> x + y }
    val sub: (Int, Int) -> Int = { x, y -> x - y }
    val mul: (Int, Int) -> Int = { x, y -> x * y }

    val div: (Int, Int) -> Int = { x, y ->
        if (y == 0) {
            throw IllegalArgumentException("Error (Dibagi dengan 0)")
        } else {
            x / y
        }
    }

    val tests = listOf(
        Contoh(10, 5, add, "+"),
        Contoh(10, 5, sub, "-"),
        Contoh(10, 5, mul, "*"),
        Contoh(10, 5, div, "/"),
        Contoh(10, 0, div, "/"),
        Contoh(-8, 2, div, "/")
    )

    for (test in tests) {
        try {
            val result = fungsiKalkulator(test.a, test.b, test.operasi)
            println("${test.a} ${test.simbol} ${test.b} = $result")
        } catch (e: IllegalArgumentException) {
            println("${test.a} ${test.simbol} ${test.b} = ${e.message}")
        }
    }
}
