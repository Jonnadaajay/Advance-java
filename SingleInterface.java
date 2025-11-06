interface Parent1
{
void method1();
}
interface Parent2
{
void method2();
}
class Child implements Parent1
{
public void method1()
{
System.out.println("Hello");
}
public void method2()
{
System.out.println("Java");
}
}
public class SingleInterface
{
public static void main(String[] args)
{
Child s = new Child();
s.method1();  
}
}
