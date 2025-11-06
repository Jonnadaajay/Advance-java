import java.util.*;

class Evenodd
{

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = sc.nextInt();

        if (number == 0)
        {
            System.out.println("The number is zero.");
        }
        else if (number % 2 == 0)
        {
            System.out.println(number + " is even.");
        }
        else
        {
            System.out.println(number + " is odd.");
        }
    }
}