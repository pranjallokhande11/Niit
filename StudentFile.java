import java.io.*;

public class StudentFile
{
    public static void main(String args[]) throws Exception
    {
        FileWriter fw = new FileWriter("student.txt");

        fw.write("Roll No: 1\n");
        fw.write("Name: Rahul\n");
        fw.write("Marks: 85\n");

        fw.close();

        FileReader fr = new FileReader("student.txt");

        int ch;

        while((ch = fr.read()) != -1)
        {
            System.out.print((char)ch);
        }

        fr.close();
    }
}