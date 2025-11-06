interface NewInterface
{
int b=9;
void message1();
}
interface NewInterface2
{
int c=9;
void message2();
}
class Print implements NewInterface,NewInterface2
{
public void message1()
{
System.out.println("hai friendsssss");
}
public void message2()
{
System.out.println("Bye friendsssss");
}
}
class MainInterface2
{
public static void main(String args[])
{
Print pri=new Print();
pri.message1();
pri.message2();
System.out.println(pri.b);
System.out.println(pri.c);
}
}
