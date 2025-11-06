import java.util.*;
class Customer extends Thread
{
static int balance = 1000;
public void run()
{
synchronized(Customer.class)
{
System.out.println(getName()+"is trying to withdraw 700");
if(balance >= 700)
{
System.out.println(getName()+"is proceeding...");
balance = balance - 700;
System.out.println(getName()+"Completed withdrawal. Remaining balance:"+balance);
}
else
System.out.println("Insufficient funds for"+getName());
}
}
}
public class WithSynchronization
{
public static void main(String args[])
{
Customer c1 = new Customer();
Customer c2 = new Customer();
c1.setName("Customer-1");
c2.setName("Customer-2");
c1.start();
c2.start();
}
}