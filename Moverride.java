import java.io.*;
class Parent
{
void display()
{
System.out.println("This is the Parent class method");
}
}
class Child extends Parent
{
void display()
{
System.out.println("This is the Child class method");
}
}
public class Moverride
{
public static void main(String[] args)
{

Parent obj = new Child(); // Dynamic binding
obj.display();
}
}
