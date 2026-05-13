import java.util.Scanner;

class MarksOutOfBoundException extends Exception
{
    MarksOutOfBoundException(String msg)
    {
        super(msg);
    }
}

public class ExceptionDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            if(marks > 100)
            {
                throw new MarksOutOfBoundException(
                        "Marks Out Of Bound");
            }

            System.out.println("Marks: " + marks);
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}