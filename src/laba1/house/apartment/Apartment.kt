package house.apartment

import house.people.Person

class Apartment(
    street: String,
    house: String,
    apartmentNumber: Int,
    private val roomCount: Int
) {
    val address: Address = Address(street, house, apartmentNumber)

    private val rooms: MutableList<Person?> = MutableList(roomCount) { null }

    fun acceptTenant(person: Person) {
        val index = rooms.indexOfFirst { it == null }
        if (index != -1) {
            println("Принят жилец: $person")
            rooms[index] = person
            person.address = address
            println("Адрес квартиры: $address")
        } else {
            println("Нет свободных комнат для $person")
        }
    }

    fun releaseTenant(person: Person) {
        val index = rooms.indexOfFirst { it == person }
        if (index != -1) {
            println("Отпущен жилец: $person")
            rooms[index] = null
            person.address = null
            println("Подтверждение: $person выселен.")
        } else {
            println("$person не найден среди жильцов.")
        }
    }

    fun printTenants() {
        println("Квартира по адресу: $address")
        rooms.forEachIndexed { idx, tenant ->
            println("Комната ${idx + 1}: ${tenant ?: "свободна"}")
        }
    }
}
