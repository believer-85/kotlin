fun main() {
    // write a program that takes 2 numbers as parameters and finds the sum of the 2 numbers
    addition(20,30);
    // write a program that finds the largest numbers in an array of integers
    largest()
}
fun addition(num1:Int,num2:Int) {
    
    var ans = num1 + num2;
    println("the sum is $ans");
}
fun 
largest() {
    var numbers = arrayOf(12,14,7,3,2,5);
    var max = numbers[0]
    for(t in numbers){
        if (t > max){
            max = t;
        }        
    }
    println("largest number $max")
}