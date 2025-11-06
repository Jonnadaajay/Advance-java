public class Throw
{
public static void validate(int a)
{
if(a<20)
throw new ArithmeticException("Person is not eligible to vote");
else
System.out.println("Person is eligible to vote");
}
public static void main(String args[])
{
validate(20);
}
}