class Room
{
double length, height, width;
void setData(double a, double b, double c)
{
length=a;
width=b;
height=c;
}
double volume()
{
return length*width*height;
}
}
class Room2
{
public static void main(String args[])
{
double vol;
Room r1=new Room();
r1.setData(13.6,23.64,45.2);
vol=r1.volume();
System.out.println("Volume of Room 1 is:"+vol);
Room r2=new Room();
r2.setData(1,4,5);
vol=r2.volume();
System.out.println("Volume of Room 2 is:"+vol);
}
}

