fun main(){
    // functions with parameters without return
    addition(10,20);
    name("Moses", "Michael")
    multiplication(5)
    println("The subtraction is ${subtraction(20,100)}")
    println("The factorial is ${factorial(5)}")

}
fun addition(num1:Int, num2:Int){
    var ans = num1 + num2;
    println("the sum is $ans")
}
// create a function that takes in 2 parameters first naem, last name and returns full name
fun name(firstName:String, secondName:String){
    println("The name is $firstName $secondName");
}

// create a function that takes in 1 parameter and returns the mathematical table starting 1 to 10
fun multiplication(num3:Int){
    for (num4 in 1..10){
        println("$num3 x $num4 = ${num3 * num4}")
    }
}

// functions with parameters with return
fun subtraction(num7:Int, num8:Int):Int{
    var ans = num8 - num7;
    return ans;
}

// create a function that takes in a number and returns its factorial
fun factorial(num11:Int):Int{
    var result = 1;
    for(digit in 1..num11){
        result = result * digit;
    }
    return result;
}
















