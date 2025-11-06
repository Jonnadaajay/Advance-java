class ThreadA extends Thread
{
int total=0;
public void run()
{
synchronized(this)
{
System.out.println("child Thread perform task");
for(int i=1;i<=10;i++)
{
total=total+i;
}
System.out.println("After completion of Task child Thread send notification to main Thread");
this.notify();
}
}
}
class ITCDemo
{ 
public static void main(String args[])throws InterruptedException
{ 
ThreadA b=new ThreadA(); 
b.start(); 
synchronized(b) 
{ 
System.out.println("main Thread wait() untill get notification"); 
b.wait(); 
} 
System.out.println(b.total);
} 
}
