package ToWeek8;
class Employee 
{   
    private int employeeID;
    private double salary;
    static String companyName;

    static
    {
        companyName = "Microsoft";
        System.out.println("Class loaded! Company: " + companyName);
    }

    public Employee() 
    {
        employeeID = 1;
        salary = 90000.00;
    }

    public void setEmployeeID(int e)
    {
        employeeID = e;
    }

    public int getEmployeeID()
    {
        return employeeID;
    }

    public void setSalary(double s)
    {
        salary = s;
    }
    public double getSalary()
    {
        return salary;
    }


    public static void main1()
    {
        System.out.println("Current company: " + companyName);
    }
}
public class EmployeePortal {
    public static void main(String[] b)
    {
        Employee employee = new Employee();
        Employee.main1();

        StringBuilder messageDemo = new StringBuilder("Log message: ");
        messageDemo.append("System start -> User Logged In");
        System.out.println();
        System.out.println("-- StringBuilder Demo --");
        System.out.println(messageDemo);

        System.out.println();
        System.out.println("-- Encapsulation Demo --");
        employee.setEmployeeID(10);
        employee.setSalary(90000.00);

        System.out.println("Employee ID: " + employee.getEmployeeID());
        System.out.println("Employee Salary: $" + employee.getSalary());

    }
}
