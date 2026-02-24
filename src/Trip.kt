import java.time.LocalTime
class Trip(
    var trainNumber: Int = 0,
    var finalDestination: String = "",
    var travelDays: Int = 0,
    var arrivalTime: LocalTime = LocalTime.MIDNIGHT,
    var parkingTime: Int = 0
) {
    constructor(
        name: String,
        trainNumber: Int,
        finalDestination: String,
        travelDays: Int,
        arrivalTime: LocalTime,
        parkingTime: Int
    ) : this(trainNumber, finalDestination, travelDays, arrivalTime, parkingTime)

    fun Info() {
        println("Номер поезда: $trainNumber" +
                "\nПункт назначения: $finalDestination" +
                "\nДни следования: $travelDays" +
                "\nВремя прибытия: $arrivalTime" +
                "\nВремя стоянки: $parkingTime мин")
    }
    fun TimeUntilArrival(startTime: LocalTime) {
        when {
            startTime == arrivalTime -> println("Поезд только прибыл")
            startTime > arrivalTime -> {
                var dif = (startTime.toSecondOfDay() / 60) - (arrivalTime.toSecondOfDay() / 60)
                println("Поезд прибл $dif мин назад")
            }
            else -> {
                var dif = (arrivalTime.toSecondOfDay() / 60) - (startTime.toSecondOfDay() / 60)
                println("Поезд прибудет через $dif мин")
            }
        }
    }
    fun TrainAtStation(nowTime: LocalTime):Boolean {
        val departureTime = arrivalTime.plusMinutes(parkingTime.toLong())
        return (nowTime == arrivalTime || (nowTime.isAfter(arrivalTime) && nowTime.isBefore(departureTime)))
    }
}
