class Addition
{
int a, b, c, x, y, d, res;
void add(int p, int q, int r) 
{
a=p;
b=q;
c=r;
d=a+b+c;
System.out.println("Addition="+d);
}
void add(int p, int q)
{
x=p;
y=q;
res=x+y;
System.out.println("Sum="+res);
}
}
class MethodOverloading
{
public static void main(String args[])
{
Addition t=new Addition();
t.add(5,10,25);
t.add(12,17);
}
}

