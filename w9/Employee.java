package w9;


/**
 * Write a description of class Employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employee
{
    protected int employeeId;
    protected String name;
    protected int basicSalary;
    
    public Employee(int employeeId, String name, int basicSalary){
        this.employeeId=employeeId;
        this.name=name;
        this.basicSalary= basicSalary;
    }
    public double calculateBonus()
    {
        return basicSalary * 0.10;
    }
    public void displayEmployee(){
        System.out.println("employee id is: " + employeeId);
        System.out.println("the name is: " + name);
        System.out.println("the salary is : " + basicSalary);
    }
}