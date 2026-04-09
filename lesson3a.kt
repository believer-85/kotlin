fun main() {
    // for loops
    // looping 1 to 10
    // var counter = 0
    for(counter in 1..10){
        println("Counter is $counter");
    }

    // var counters = 10
    for(counters in 10..100){
        println("Counters is $counters");
    }
    // write a program that prints even numbers using for loop
    for(even in 0..100 step 2){
        println("Even number $even");
    }
    // write a program that prints odd numbers using for loop
    for(odd in 1..100 step 2){
        println("Odd number is $odd");
    }
    // write a program to print 100 to 1
    for(num in 100 downTo 1){
        println("the number is $num");
    }

    // even numbers 100 to 1
    for(digit in 100 downTo 0 step 2){
        println("Even number $digit");
    }

    // print a mathematical table of 5 startin from 1 to to 10
    for(multiple in 1..10){
        var ans = 5 * multiple;
        println("5 X $multiple = $ans")
    }

    // write a program that prints  the factorial of 5 using a for loop
    //  first solution: ascending method
    var solution = 1;
    var target = 5;
    for(num in 1.. target){
        solution = solution * num;
        println("$solution");
    }
    println("Final answer is $solution")


    // second solution; Descending method
    var product = 5;
    var fact = 1;
    for(num in product downTo fact){
        fact = fact * num
        println("$fact")
    }
    println("the factorial is $fact")
}