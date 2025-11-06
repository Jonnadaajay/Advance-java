interface parent1
{
abstract void show();
}
interface parent2 
{
abstract void output();
}
interface parent4
{
int b=10;
}
interface parent3 extends parent1,parent2,parent4
{
abstract void input();
}
class Test implements parent3
{
public void show()
{
System.out.println("Hello");
}
public void output()
{
System.out.println("byee");
}
public void input()
{
System.out.println("hai");
}
}
class Interfaces4
{
public static void main(String[] args)
{
Test ob = new Test();
ob.show();
ob.input();
ob.output();
System.out.println(ob.b);
}
}