import java.util.*;
class EvenOrOdd
{
    public static void main(String args[])
    {
        int marks;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your marks:");
        marks=sc.nextInt();
        if(marks>=35)
        System.out.println("Pass");
        else
        System.out.println("Fail");
    }
}