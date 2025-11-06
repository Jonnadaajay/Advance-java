//21. write a java program to print given prime or not

import java.util.*;

class Prime
{
public static void main(String[] args)
{
int n, p, j;
Scanner sc = new Scanner(System.in);
System.out.println("enter a number");
n = sc.nextInt();
System.out.println("Primenumber are:");
for(i=2;I<n;i++)
{
p = 0;
for (j = 1; j <= i; j++)
{
if (i % j == 0)
p++;
}
if (p == 2)
System.out.println("given number is prime");
else
System.out.println("given number is not prime");
}
}
}