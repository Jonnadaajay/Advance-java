interface parent1
{
method1();
}
interface parent2
{
method2();
}
class Child implements parent1,parent2
{
method1
{
system.out.println("Hello");
}
method2
{
system.out.println("Java")
}
}
class Interface
{
public static void main(String args[])
{
Child s=new Child();
s.method1();
s.method2();
}
}