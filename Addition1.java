package mypack;
import java.lang.*;
public class Addition1
{
int a, b;
public int sum(int p, int q)
{
a=p;
b=q;
return a+b;
}
}         
import mypack.Addition;
class ClassPackage
{
public static void main(String args[])
{
Addition o1=new Addition();
int r= o1. sum(50,75);
System.out.println("Sum="+r);
}
}
