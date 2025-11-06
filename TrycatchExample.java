class TrycatchExample
{
public static void main(String args[])
{
try
{
try
{
int a;
a=90/0;
System.out.println(a);
}
catch(ArithmeticException e)
{
System.out.println("exception arithetic found");
}
int p[]={20,36,7};
System.out.println(p[7]);
}
catch(ArrayIndexOutOfBoundsException i)
{
System.out.println("exception array found");
}
}
}