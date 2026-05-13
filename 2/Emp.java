package employee;

public class Emp
{
    String name;
    int id;
    double basic,hra,da,pf,gross,net;

    public Emp(String n,int i,double b)
    {
        name=n;
        id=i;
        basic=b;
    }

    public void calculate()
    {
        hra=basic*0.20;
        da=basic*0.10;
        pf=basic*0.12;

        gross=basic+hra+da;
        net=gross-pf;
    }

    public void display()
    {
        System.out.println("Name: "+name);
        System.out.println("Gross Pay: "+gross);
        System.out.println("Net Pay: "+net);
    }
}