fun main() {
    println("--- Onlayn Do‘kon ---")

    while (true) {
        println(
            """
            1. Sotuvchi sifatida kirish
            2. Xaridor sifatida kirish
            3. Chiqish
            """
        )
        print("Tanlang: ")
        when (readln().toInt()) {
            1 -> SystemApp.panel1()
            2 -> SystemApp.panel2()
            3 -> {
                println("Dastur yakunlandi.")
                return
            }
            else -> println("Notogri tanlov.")
        }
    }
}
