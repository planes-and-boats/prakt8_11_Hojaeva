import java.time.LocalTime
fun main() {
    try {
        val trips = Array(3){i-> Trip()}
        for ( i in 0..2) {
            println("Введите данные для поездки ${i + 1}:")
            print("Номер поезда: ")
            trips[i].trainNumber = readln().toInt()
            print("Пункт назначения: ")
            trips[i].finalDestination = readln()
            print("Дни следования: ")
            trips[i].travelDays = readln().toInt()
            print("Время прибытия: ")
            trips[i].arrivalTime = LocalTime.parse(readln())
            print("Время стоянки: ")
            trips[i].parkingTime = readln().toInt()
            while (trips[i].parkingTime < 0) {
                print("trips[i].parkingTime ")
                trips[i].parkingTime = readln().toInt()
            }
        }
        for (i in 0..2) {
            println("Информация о поезде ${i + 1}")
            trips[i].Info()
            print("Расчитаем время до прибытия поезда." +
                    "\nВведите текущее время: ")
            trips[i].TimeUntilArrival(LocalTime.parse(readln()))
            print("Находится ли поезд на станции?" +
                    "\nВведите текущее время: ")
            println("Результат: " + trips[i].TrainAtStation(LocalTime.parse(readln())))
        }

    }
    catch (e:NumberFormatException) {
        println("неверный формат данных")
    }
    catch (e: Exception) {
        println("Ошибка при вводе данных. Возможно, неверный формат времени.")
    }
}