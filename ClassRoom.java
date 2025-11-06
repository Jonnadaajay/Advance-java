class Room
{
float length, width, height;
void vol()
{
float vol=length*width*height;
System.out.println("Volume of the room:"+vol);
}
}
class ClassRoom
{
public static void main(String args[])
{
Room r503=new Room();
r503.length=12.4f;
r503.width=7.9f;
r503.height=32.1f;
r503.vol();
}
}