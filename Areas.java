class Area
{
int a ,b ,c ,y , z, rect, sqa;
double len, w, x, tri;
void area(int p)
{
a=p;
sqa=4*a;
System.out.println("area of the Square:"+sqa);
}
void area(int p, int q)
{
b=p;
c=q;
rect=2*p+2*q;
System.out.println("Area of Rectangle is:"+rect);
}
void area(double p, double q)
{
len=p;
w=q;
x=p+q;
tri=x%2;
System.out.println("Area of traiangle is:"+tri);
}
}
class Areas
{
public static void main(String args[])
{
Area t=new Area();
t.area(5);
t.area(12,17);
t.area(6,6);
}
}



