

class Xaridor(
    val ism: String,
    var balans: Double,
    val login: String,
    val parol: String
) {
    fun menyu() {
        while (true) {
            println(
                """
                --- Xaridor menyusi ---
                1. Do‘konlarni ko‘rish
                2. Balansni ko‘rish
                3. Balansni to‘ldirish
                4. Xarid tarixi
                5. Chiqish
                """
            )
            print("Tanlov: ")
            when (readln()) {
                "1" -> seesh()
                "2" -> println("Balans: $balans so‘m")
                "3" -> balance()
                "4" -> history()
                "5" -> return
                else -> println("Noto‘g‘ri tanlov.")
            }
        }
    }

fun seesh() {
        val magazinlar = SystemApp.magazinlar
        if (magazinlar.isEmpty()) {
            println("Hozircha hech qanday do‘kon mavjud emas.")
            return
        }

        println("--- Do‘konlar ro‘yxati ---")
        magazinlar.forEachIndexed { i, m ->
            println("${i + 1}. ${m.nomi}")
        }

        print("Tanlov: ")
        val input = readln()
        val i = input.toInt()

        if (i <= 0) {
            println("Noto‘g‘ri tanlov.")
            return
        }

        val index = i - 1
        if (index !in magazinlar.indices) {
            println("Bunday raqamli do‘kon mavjud emas.")
            return
        }

        val shop = magazinlar[index]
        shop.seep()

        print("Sotib olmoqchimisiz? (ha/yoq): ")
        val choice = readln().lowercase()
        if (choice == "ha") {
            buyp(shop)
        } else {
            println("Xarid bekor qilindi.")
        }
    }


fun buyp(shop: Shop) {
        print("Mahsulot nomi: ")
        val nom = readln()
        val mahsulot = shop.getMahsulotlar().find { it.nomi.equals(nom, true) }

        if (mahsulot == null) {
            println("Mahsulot topilmadi.")
            return
        }

        print("Nechta olmoqchisiz? ")
        val soni = readln().toInt()
        if (soni <= 0 || soni > mahsulot.soni) {
            println("Noto‘g‘ri son.")
            return
        }

        val jami = mahsulot.narx * soni
        if (balans < jami) {
            println("Balansingiz yetarli emas.")
            return
        }

        balans -= jami
        mahsulot.soni -= soni
        shop.sotuvchi.balans += jami

        val record = Purchase(this, shop.sotuvchi, shop, mahsulot.nomi, mahsulot.narx, soni, jami)
        SystemApp.purchases.add(record)

        println("Xarid muvaffaqiyatli! Siz $jami so‘m to‘ladingiz.")
    }

fun history() {
        val myPurchases = SystemApp.purchases.filter { it.buyer == this }
        if (myPurchases.isEmpty()) {
            println("Hali hech narsa sotib olmagansiz.")
            return
        }
        println("--- Xarid tarixi ---")
        myPurchases.forEachIndexed { i, p ->
            println("${i + 1}. ${p.shop.nomi}: ${p.productName} x${p.quantity} = ${p.totalCost} so‘m ")
        }
    }

fun balance() {
        print("Qancha summa qo‘shmoqchisiz? ")
        val summa = readln().toDouble()
        balans += summa
        println("Yangi balans: $balans so‘m")
    }
}
