class Person {
    // properties
    var name = "Believer"
    var age = 19;
    var height = 10;
    

    // function/methods
    fun speak(){
        println("Hi I am $name")
        println("I am $age years old")
    }
    fun eat(){
        println("hi am $name and i love eating")
    }
    fun action(){
        println("$name is a runner")
        println("i can jump upto $height metres")
    }
    fun behave(){
        println("$name loves smiling")
        println("Hi am $name and i dont cry")
    }

    
}
class Cars {
    // properties
    var brand = "Volkswagen";
    var model = "SUVs";
    var speed = 250

    // functions
    fun accelerate() {
        println("the acceleration of $model is $speed km/h")
    }
    fun brakes(){
        println("$brand brake has an instateneous speed brake of 5.9seconds")
    }
}

fun main(){
    var myObject = Person();
    myObject.speak();
    myObject.eat();
    myObject.action();    
    myObject.behave();
    var myObjects = Cars();
    myObjects.accelerate();
    myObjects.brakes();

}

// create a car object with the following properties brand, model and speed with the following functionality accelerate and brake
