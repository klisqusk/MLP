//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import house.apartment.Apartment
import house.people.Student
import house.people.Worker


fun main() {
    val apartment = Apartment("Мошенского", "100а", 33, 4) //создаем обьект квартиру
//жильцы
    val student = Student("Ксения", "Ковалевич")
    val worker = Worker("Вероника", "Киричук")
//реализация диаграммы последовательностей
    student.study()
    worker.work()
    worker.settle(apartment)
    apartment.printTenants()
    worker.evict(apartment)
    apartment.printTenants()
}
