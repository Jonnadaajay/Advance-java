interface Parent1
{
void print();
}
interface Parent2
{
void share();
}
interface Parent3
{
void edit();
}
class Document extends Parent1, Parent2, Parent3
{
private String content;
public Document()
{
this.content = content;
}
public void print()
{
System.out.println("Welcome first interface");
}
public void share()
{
System.out.println("welcome to second interface");
}
public void edit()
{
System.out.println("welcome to third interface");
}
}
public class ThreeInterfaces
{
public static void main(String[] args)
{
Document d = new Document("Meeting Notes");
d.print();
d.share();
d.edit();
System.out.println(obj.b);
}
}


