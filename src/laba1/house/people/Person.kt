package house.people

import house.apartment.Apartment

// Абстрактный класс персон
abstract class Person(
    //первичный конструктор
    protected val firstName: String,
    protected val lastName: String
) {
    //абстрактный конструктор
    abstract fun settle(apartment: Apartment)
    abstract fun evict(apartment: Apartment)

    override fun toString(): String = "$firstName $lastName"
}
