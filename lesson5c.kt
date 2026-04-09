open class Animal(){
    fun eat(){
        println("This animal eats food")

    }
}
class Dog: Animal(){
    fun bark(){
        println("The dog is barking")
    }
}
class Cat: Animal(){
    fun puspus(){
        println("The cat is meowing")
    }
}


fun main(){
    // inheritance   
    var myDog = Dog();
    myDog.bark();
    myDog.eat();
    var myCat = Cat();
    
    myCat.puspus();
}