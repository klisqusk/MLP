package house.apartment

class Address(
    val street: String,
    val house: String,
    val apartmentNumber: Int
) {
    override fun toString(): String = "ул. $street, дом $house, кв. $apartmentNumber"
}
