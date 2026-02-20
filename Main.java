importjava.util.;
abstract class Animal
{

abstract void makeSound();
void eat()
{
System.out.println("Animal can eat");
}
}
class Dog extends Animal
{
void makeSound() // provide implementation of abstract method
{
System.out.println("Bark bark");
}
}
class Main
{
public static void main(String[] args)
{
Dog d1 = new Dog();// create an object of Dog class
d1.makeSound();
d1.eat();
}
}