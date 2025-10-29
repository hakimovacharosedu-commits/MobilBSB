class Shop(val nomi: String, val sotuvchi: Seller) {
  val mahsulotlar = mutableListOf<Mahsulot>()

    fun menyu() {
        while (true) {
            println(
                """
                --- $nomi do‘koni ---
                1. Mahsulot qo‘shish
                2. Mahsulotni o‘chirish
                3. Narxni o‘zgartirish
                4. Mahsulotlarni ko‘rish
                5. Chiqish
                """
            )
            print("Tanlov: ")
            when (readln()) {
                "1" -> addp()
                "2" -> delete()
                "3" -> change()
                "4" -> seep()
                "5" -> return
                else -> println("Noto‘g‘ri tanlov.")
            }
        }
    }

 fun addp() {
        print("Mahsulot nomi: ");
     val nom = readln()
        print("Narxi: ");
     val narx = readln().toDouble()
        print("Soni: ");
     val soni = readln().toInt()

        val umumiy = narx * soni
        if (sotuvchi.balans < umumiy) {
            println("Balansingiz yetarli emas.")
            return
        }

        sotuvchi.balans -= umumiy
        val mavjud = mahsulotlar.find { it.nomi == nom }
        if (mavjud != null) {
            mavjud.soni += soni
            println("$nom soni yangilandi: ${mavjud.soni}")
        } else {
            mahsulotlar.add(Mahsulot(nom, narx, soni))
            println("Yangi mahsulot qo‘shildi.")
        }
    }

 fun delete() {
        print("O‘chirmoqchi bo‘lgan mahsulot: ")
        val nom = readln()
        val m = mahsulotlar.find { it.nomi == nom }
        if (m != null) {
            mahsulotlar.remove(m)
            println("$nom o‘chirildi.")
        } else println("Topilmadi.")
    }

 fun change() {
        print("Mahsulot nomi: "); val nom = readln()
        val m = mahsulotlar.find { it.nomi == nom }
        if (m != null) {
            print("Yangi narx: "); m.narx = readln().toDouble()
            println(" Yangilandi.")
        } else println("Topilmadi.")
    }

    fun seep() {
        if (mahsulotlar.isEmpty()) println("Mahsulot yo‘q.")
        else {
            println("--- $nomi mahsulotlari ---")
            mahsulotlar.forEachIndexed { i, m ->
                println("${i + 1}. ${m.nomi} - ${m.narx} so‘m (${m.soni} ta)")
            }
        }
    }

    fun getMahsulotlar() = mahsulotlar
}
