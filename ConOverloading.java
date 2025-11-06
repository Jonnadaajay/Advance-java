class Rectangle
{
int l, b;
Rectangle(int x, int y)
{
l = x;
b = y;
}
l=b=x;
}
Rectangle()
{
l = 5;
b = 8;
}
int calArea()
{
return l*b;
}
}
class ConOverloading
{
public static void main(String args[])
{
rectangle r1=new rectangle();
System.out.println("Area of r1="+r1.calArea())
}
}