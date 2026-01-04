package w9;


/**
 * Write a description of class ContractEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ContractEmployee extends Employee
{
    private int workingDays;
    
    public ContractEmployee(int employeeId, String name, int basicSalary, int workingDays){
    super(employeeId,name,basicSalary);
    this.workingDays=workingDays;
    }
    public double calculateTotalSalary(){
        return basicSalary*workingDays;
    }
    public void displayEmployee(){
        super.displayEmployee();
        System.out.println("working days : " + workingDays);
        System.out.println("total salary is " + calculateTotalSalary());
    }
}