class Base
{

void display()
{
System.out.println("This is Base class");
}
}

class Derived extends Base
{
public void deriveMsg()
{
System.out.println("This is derived class");
}
}

public class SingleInheritance
{
public static void main(String[] args)
{
Derived d = new Derived();
d.display();
d.deriveMsg();
}
}

