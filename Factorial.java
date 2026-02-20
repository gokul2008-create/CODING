import java.util.*;
class Factorial
{
public static void main(String[] args)
{
int f=1, n, i;
n = Integer.parseInt(args[0]);
for (i = 1; i <= n; i++)
{
f = f * i;
}
System.out.println("Factorial of " + n + " is " + f);
}
}
