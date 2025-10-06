package house.people

import house.apartment.Address
import house.apartment.Apartment

abstract class Person(
    protected val firstName: String,
    protected val lastName: String
) {
    var address: Address? = null

    abstract fun settle(apartment: Apartment)
    abstract fun evict(apartment: Apartment)

    override fun toString(): String = "$firstName $lastName"
}
