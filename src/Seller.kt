class Seller(val ism: String, var balans: Double, val login: String, val parol: String) {
  val magazinlar = mutableListOf<Shop>()

    fun menyu() {
        while (true) {
            println(
                """
                --- Sotuvchi menyusi ---
                1. Magazin yaratish
                2. Magazinlarimni ko‘rish
                3. Balansni ko‘rish
                4. Balansni to‘ldirish
                5. Magazinlarni boshqarish
                6. Statistikani ko‘rish
                7. Chiqish
                """
            )
            print("Tanlov: ")
            when (readln()) {
                "1" -> create()
                "2" -> see()
                "3" -> println(" Balans: $balans so‘m")
                "4" -> add()
                "5" -> control()
                "6" -> statistics()
                "7" -> return
                else -> println("Notogri tanlov.")
            }
        }
    }

 fun create() {
        print("Yangi magazin nomi: ")
        val nom = readln()
        if (magazinlar.any { it.nomi.equals(nom, true) }) {
            println("'$nom' nomli magazin allaqachon mavjud.")
            return
        }
        val yangi = Shop(nom, this)
        magazinlar.add(yangi)
        SystemApp.magazinlar.add(yangi)
        println("'$nom' nomli magazin yaratildi!")
    }

  fun see() {
        if (magazinlar.isEmpty()) {
            println("Sizda hali magazin yo‘q.")
            return
        }
        println("--- Sizning magazinlaringiz ---")
        magazinlar.forEachIndexed { i, m -> println("${i + 1}. ${m.nomi}") }
    }

   fun add() {
        print("Qancha summa qo‘shmoqchisiz? ")
        val summa = readln().toDouble()
        balans += summa
        println("Yangi balans: $balans so‘m")
    }

    fun control() {
        if (magazinlar.isEmpty()) {
            println("Hali magazin yo‘q.")
            return
        }

        see()

        print("Tanlov: ")
        val input = readln()
        val i = input.toInt()

        if (i <= 0) {
            println("Noto‘g‘ri tanlov.")
            return
        }

        val index = i - 1
        if (index !in magazinlar.indices) {
            println("Bunday magazin mavjud emas.")
            return
        }

        magazinlar[index].menyu()
    }


fun statistics() {
        val mySales = SystemApp.purchases.filter { it.seller == this }
        if (mySales.isEmpty()) {
            println("Hali hech kim sizdan xarid qilmagan.")
            return
        }

        val byBuyer = mySales.groupBy { it.buyer.ism }
        println("--- Xaridorlar ro‘yxati ---")
        byBuyer.forEach { (buyer, purchases) ->
            val sum = purchases.sumOf { it.totalCost }
            println("$buyer — ${purchases.size} ta xarid, jami $sum so‘m")
        }

        val bestProduct = mySales.groupBy { it.productName }.maxByOrNull { it.value.sumOf { p -> p.quantity } }

        if (bestProduct != null) {
            val totalSold = bestProduct.value.sumOf { it.quantity }
            println("Eng ko‘p sotilgan mahsulot: ${bestProduct.key} ($totalSold dona)")
        }
    }

    fun getMagazinlar() = magazinlar
}
