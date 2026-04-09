fun main(){
    // school grading system
    val marks = 85;
    if(marks >= 0 && marks <=30){
        println("You've failed");
    }else if(marks > 30 && marks <= 50){
        println("average");
    }else if(marks > 50 && marks <= 70){
        println("above average");
    }else if(marks > 70 && marks <= 100){
        println("You've passed");
    }else {
        println("Enter the correct marks")
    }
}
