class Student {
String name;
int age;
static String college = "Aditya University";
Student()
{
this("Ajay", 19);
}
Student(String n, int a)
{
name = n;
age = a;
}
void display()
{
System.out.println("Name: " + name + ", Age: " + age + ", College: " + college);
}
}
class StaticKey
{
public static void main(String args[])
{
Student s1 = new Student();
s1.display();
Student s2 = new Student();
}
}


