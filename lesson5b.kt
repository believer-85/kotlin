class Square{
    var width = 5.0
    var height = 5.0


    fun calculate_area(){
        var area = height * width;
        println("Area of a square is $area")
    }
}
class Modulus{
    var num1 = 200;
    var num2 = 25;

    fun calc_modulus(){
        var modulus = num1 % num2;
        println("MOdulus is $modulus")
    }
}









fun main() {
    var myShape = Square();
    myShape.calculate_area();
    var myModulus = Modulus();
    myModulus.calc_modulus();
}