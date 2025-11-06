class Add
{
int x,y,z,a,b,c;
void add(int x, int y)
{
x=x;
y=y;
z=x+y;
System.out.println("addition ="+z);
}
void sub(int a, int b)
{
a=a;
b=b;
c=a-b;
System.out.println("Subtraction is="+c);
}
}
class Addition
{
public static void main(String args[])
{
Add ob1=new Add();
ob1.add(10,20);
Add ob2=new Add();
ob2.sub(200,100);
}
}

