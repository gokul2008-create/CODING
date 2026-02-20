import util.io.*;
class Counter
{
public static void main(String[] args)
{
String Str = "Welcome to CSA Department 123!@#";
int letterCount = 0;
int digitCount = 0;
int specialCharCount = 0; // This will count characters that are not letters, digits, or
whitespace
char[] ch = Str.toCharArray(); // Convert the string to a character array for iteration
for (int i = 0; i < ch.length; i++)
{
char c = ch[i];
System.out.print(c);
if (Character.isLetter(c))
{
letterCount++;
}
else if (Character.isDigit(c))
{

digitCount++;
}
else if (!Character.isWhitespace(c))
{
specialCharCount++; // Count as special character if it's not a letter, digit, or whitespace
}
}
System.out.println("Original String: \"" + Str + "\"");
System.out.println("Total Letters: " + letterCount);
System.out.println("Total Digits: " + digitCount);
System.out.println("Total Special Characters : " + specialCharCount);
}
}