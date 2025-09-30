package house.apartment

import house.people.Person
//квартира
class Apartment(
    street: String,
    house: String,
    apartmentNumber: Int,
    private val roomCount: Int
) {
    // приватный обьект класса адрес
    private val address: Address = Address(street, house, apartmentNumber)

    // приватный список жильцов
    private val rooms: MutableList<Person?> = MutableList(roomCount) { null }

    // принять жильца
    fun acceptTenant(person: Person) {
        val index = rooms.indexOfFirst { it == null }
        if (index != -1) {
            println("Принят жилец: $person")
            rooms[index] = person
            allocateRoom(index, person)
            println("Адрес квартиры: $address")
        } else {
            println("Нет свободных комнат для $person")
        }
    }

    // выделить комнату
    private fun allocateRoom(index: Int, person: Person) {
        println("Выделена комната ${index + 1} для $person")
    }

    // отпустить жильца
    fun releaseTenant(person: Person) {
        val index = rooms.indexOfFirst { it == person }
        if (index != -1) {
            println("Отпущен жилец: $person")
            freeRoom(index)
            println("Подтверждение: $person выселен")
        } else {
            println("$person не найден среди жильцов")
        }
    }

    // освободить комнату
    private fun freeRoom(index: Int) {
        println("Освобождена комната ${index + 1}, в ней жил ${rooms[index]}")
        rooms[index] = null
    }

    // показать всех жильцов
    fun printTenants() {
        println("Квартира по адресу: $address")
        rooms.forEachIndexed { idx, tenant ->
            println("Комната ${idx + 1}: ${tenant ?: "свободна"}")
        }
    }

    //приватный класс адрес
    private class Address(
        private val street: String,
        private val house: String,
        private val apartmentNumber: Int
    ) {
        override fun toString(): String = "ул. $street, дом $house, кв. $apartmentNumber"
    }
}