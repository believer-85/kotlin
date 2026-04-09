fun main(){
    // if else statements
    val number = 40;
    if (number > 0){
        println("Its a positive number")
    }else {
        println("its a negative number")
    }

    // write a program that checks between tow variables and returns the largest of the two
    val num1 = 20;
    val num2 = 30;
    if (num2 > num1){
        println("num2 is greater than num1")
    }else {
        println("num1 is less than num2 ")
    }
    // write a program that checks if a year is a leap year
    val year = 2024;
    if (year % 4 == 0 && year % 100!=0 || year % 400 == 0){
        println("2026 is not a leap year")
    }else{
        println("It is a leap year")
    }

}