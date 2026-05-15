class  Animal{
    def sound(): Unit = {
        println("Animal makes a sound")
    }
}

class Dog extends Animal{
    override def sound(): Unit = {
        println("Dog barks")
    }
}

class Cat extends Animal{
    override def sound(): Unit = {
        println("Cat meows")
    }
}
object PolymorphismDemo{
    def main(args:Array[String]):Unit={
        val dog = new Dog()
        val cat = new Cat()
        dog.sound()
        cat.sound()
    }
}