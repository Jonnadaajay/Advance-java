import java.lang.*;

class base
{
void output()
{
System.out.println("this is parent class");
}
}
class Derived extends base 
{
void display()
{
System.out.println("this is child1 class");
}
}
class heritance extends Derived 
{
void input()
{
System.out.println("this is child2 class");
}
}

class MulInheritance
{
public static void main(String arg[])
{
heritance d = new heritance();
d.output();
d.display();
d.input();
}
}