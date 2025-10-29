data class Purchase(
    val buyer: Xaridor,
    val seller: Seller,
    val shop: Shop,
    val productName: String,
    val price: Double,
    val quantity: Int,
    val totalCost: Double,
)
