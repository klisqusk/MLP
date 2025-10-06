package house.people

import house.apartment.Apartment

class Worker(firstName: String, lastName: String) : Person(firstName, lastName) {
    fun work() {
        println("Рабочий $this работает.")
    }

    override fun settle(apartment: Apartment) {
        println("Рабочий $this хочет заселиться...")
        apartment.acceptTenant(this)
    }

    override fun evict(apartment: Apartment) {
        println("Рабочий $this выселяется...")
        apartment.releaseTenant(this)
    }
}
