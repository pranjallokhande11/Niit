class Employee
{
    String name;
    String dob;
    int id;

    Employee(String n, String d, int i)
    {
        name = n;
        dob = d;
        id = i;
    }

    void display()
    {
        System.out.println("Employee Name: " + name);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Employee ID: " + id);
    }
}

class Manager extends Employee
{
    double salary;

    Manager(String n, String d, int i, double s)
    {
        super(n, d, i);
        salary = s;
    }

    void display()
    {
        super.display();

        System.out.println("Salary: " + salary);
    }
}

class SalesManager extends Manager
{
    double commission;

    SalesManager(String n, String d, int i, double s, double c)
    {
        super(n, d, i, s);
        commission = c;
    }

    void display()
    {
        super.display();

        System.out.println("Commission: " + commission);
    }
}

public class EmployeeDemo
{
    public static void main(String args[])
    {
        SalesManager sm = new SalesManager(
                "Rahul",
                "10-05-2004",
                101,
                50000,
                10000);

        sm.display();
    }
}