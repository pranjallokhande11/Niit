import employee.Emp;

public class SalaryDemo
{
    public static void main(String args[])
    {
        Emp e = new Emp("Rahul",101,50000);

        e.calculate();
        e.display();
    }
}