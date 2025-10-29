object SystemApp {
    val sotuvchilar = mutableListOf<Seller>()
    val xaridorlar = mutableListOf<Xaridor>()
    val magazinlar = mutableListOf<Shop>()
    val purchases = mutableListOf<Purchase>()

    fun panel1() {
        println("--- Sotuvchi ---")
        print("1. Kirish | 2. Ro‘yxatdan o‘tish: ")
        when (readln().toInt()) {
            1 -> {
                val s = login1()
                if (s != null) {
                    s.menyu()
                } else {
                    println("Login yoki parol notogri.")
                }
            }
            2 -> {
                val s = register1()
                println("✅ Ro‘yxatdan o‘tildi!")
                s.menyu()
            }
        }
    }

    fun panel2() {
        println("--- Xaridor ---")
        print("1. Kirish | 2. Ro‘yxatdan o‘tish: ")
        when (readln().toInt()) {
            1 -> {
                val x = login2()
                if (x != null){
                    x.menyu()
                } else{
                    println("Login yoki parol noto‘g‘ri.")
                }
            }
            2 -> {
                val x = register2()
                println("✅ Ro‘yxatdan o‘tildi!")
                x.menyu()
            }
        }
    }

fun register1(): Seller {
        print("Ism: "); val ism = readln()
        print("Login: "); val login = readln()
        print("Parol: "); val parol = readln()
        val s = Seller(ism, 0.0, login, parol)
        sotuvchilar.add(s)
        return s
    }

  fun login1(): Seller? {
        print("Login: "); val login = readln()
        print("Parol: "); val parol = readln()
        return sotuvchilar.find { it.login == login && it.parol == parol }
    }

    fun register2(): Xaridor {
        print("Ism: "); val ism = readln()
        print("Login: "); val login = readln()
        print("Parol: "); val parol = readln()
        val x = Xaridor(ism, 0.0, login, parol)
        xaridorlar.add(x)
        return x
    }

 fun login2(): Xaridor? {
        print("Login: "); val login = readln()
        print("Parol: "); val parol = readln()
        return xaridorlar.find { it.login == login && it.parol == parol }
    }
}
