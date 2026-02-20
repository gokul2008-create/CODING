import java.io.*;
class Addition
{
public int sum(int a, int b) // Add two integer values
{
int add = a + b;
return add;
}
public int sum(int a, int b, int c) // Add three integer values
{
int add = a + b + c;
return add;
}
}
class Calc
{
public static void main(String[] args)
{
Addition ob = new Addition();
int add1 = ob.sum(5, 5); // Calling method to sum 2 numbers
System.out.println("Addition of the two integer value: " + add1); // Printing Addition of
2 numbers
int add2 = ob.sum(10, 20, 30); // Calling method to sum 3 numbers
System.out.println("Addition of the three integer value: " + add2); // Printing Addition of
3 numbers
}
}