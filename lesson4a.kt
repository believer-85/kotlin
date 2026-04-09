fun main() {
    // Functions without parameters
    addition();
    modulus();
    even()
    largest()
}
fun addition(){
    var num1 = 10;
    var num2 = 20;
    var ans = num1 + num2;
    println("The sum is $ans");
}
fun modulus(){
    var num3 = 50;
    var num4 = 20;
    var solution = num3 % num4;
    println("the modulus is $solution");
}

// create a function that checks if a number is even and prints true to the terminal if it 
fun even(){
    var num5 = 6;
    if (num5 % 2==0){
        println("true");        
    }
    else{
      println("False");
    }
}

// create a function that finds the largest number between 2 variables
fun largest(){
    var num6 = 20;
    var num7 = 25;
    if (num6 > num7){
        println("larger one $num7")
    }else{
        println("less larger one $num6")
    }
}