//Hie Inheritance
import java.lang.*;
class Parent
{
void output()
{
System.out.println("this is Parent class");
}
}
class Son extends Parent
{
void display()
{
System.out.println("this is Son class");
}
}
class Daughter extends Parent 
{
void input()
{
System.out.println("this is Daughter class");
}
}
class HieInheritance
{
public static void main(String arg[])
{
Son obj = new Son();
obj.output();
obj.display();
Daughter obj1 = new Daughter();
obj1.input();	
}
}