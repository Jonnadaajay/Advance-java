interface Parent1
{
public void method1();
}
interface Parent2 extends Parent1
{
public void method2();
}
class Child implements Parent2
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
public class InterfaceExtends
{
public static void main(String[] args)
{
Child s = new Child();
s.method1(); 
s.method2(); 
}
}
