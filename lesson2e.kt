fun main(){
    // when statements
    // grading system
    val marks = 80;
    when(marks){
        in 0..30 -> println("You've failed, $marks");
        in 31..50 -> println("Average, $marks");
        in 31..50 -> println("Average, $marks");
        in 71..100 -> println("You've passed, $marks");
        else -> println("enter correct marks, $marks")
    }
}