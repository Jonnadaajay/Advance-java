class Room
{
float x, y, z;
void mcaRoom(float a, float b, float c)
{
x=a;
y=b;
z=c;
}
void vol()
{
float v=x*y*z;
System.out.println("Volume+"+v);
}
}
class RoomNo
{
public static void main(String args[])
{
Room r512=new Room();
r512.mcaRoom(11.24, 24.62, 32.21);
r512.vol();
}
}
