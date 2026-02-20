import java.io.*;
class File
{
public static void main(String args[])
{
RandomAccessFile newfile;
try
{
newfile = new RandomAccessFile("new.txt", "rw");
newfile.seek(newfile.length());
BufferedReader reader = new BufferedReader (new
InputStreamReader(System.in));
System.out.println("Enter the text to be updated:");
String s = reader.readLine();
newfile.writeBytes(s + "\n");
newfile.close();
System.out.println("Text appended successfully.");

}
catch (IOException e)
{
System.out.println("Error: " + e.getMessage());
}
}
}