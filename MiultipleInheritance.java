import java.io.*;
interface Walk
{
void walk();
}
interface Swim
{
void swim();
}

class Duck implements Walk,Swim // Implement the interfaces in a class
{
public void walk()
{
System.out.println("Duck is walking.");
}
public void swim()
{
System.out.println("Duck is swimming.");
}
}
// Use the class to call the methods from the interfaces
class Main
{
public static void main(String[] args)
{
Duck duck = new Duck();
duck.walk();
duck.swim();

}
}