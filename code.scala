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

object inheritanceDemo{
    def main(args:Array[String]):Unit={
        val dog = new Dog()
        dog.sound()
    }
}