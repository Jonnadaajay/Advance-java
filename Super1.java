class Cat
{
String name="Cat";
Cat()
{
System.out.println("Cat is created");
}
void eat()
{
System.out.println("Cat is eating");
}
}
class Dog extends Cat
{
String name="Dog";
Dog()
{
super();
System.out.println("Dog is created");
}
void eat()
{
super.eat();
System.out.println("Dog is eating");
}
void printName()
{
System.out.println(super.name);
System.out.println(name);
}
}
class Super1
{
public static void main(String args[])
{
Dog d=new Dog();
d.printName();
d.eat();
}
}

