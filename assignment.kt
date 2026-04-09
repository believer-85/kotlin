fun main() {
    val points = -1500
    when(points){
        in 0..100 -> println("You do not qualify, $points")
        in 101..400 -> println("You win a smart phone, $points")
        in 401..1000 -> println("You win a laptop, $points")
        in 1001..10000 -> println("You win a trip to canada, $points")
        else -> println("Enter the correct points")
    }
}