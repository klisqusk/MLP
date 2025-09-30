package house.people

import house.apartment.Apartment
//создаем класс с первичным конструктором
//наследование от класса персон
class Student(firstName: String, lastName: String) : Person(firstName, lastName) {
    fun study() {
        println("Студент $this учится")
    }

    override fun settle(apartment: Apartment) {
        println("Студент $this хочет заселиться")
        apartment.acceptTenant(this)
    }

    override fun evict(apartment: Apartment) {
        println("Студент $this выселяется")
        apartment.releaseTenant(this)
    }
}