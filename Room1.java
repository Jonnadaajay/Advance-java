class Room
{
float length, width, height;
void vol()
{
float vol=length*width*height;
System.out.println("Volume of the room:"+vol);
}
}
class Room1
{
public static void main(String args[])
{
Room r503=new Room();
r503.length=10.2f;
r503.width=5.6f;
r503.height=15.1f;
}
}