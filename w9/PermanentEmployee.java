package w9;


/**
 * Write a description of class PermanentEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PermanentEmployee extends Employee
{
    private int HRA;
    private int DA;
    
    public PermanentEmployee(int employeeId, String name, int basicSalary,int HRA, int DA){
        super(employeeId,name,basicSalary);
        this.HRA=HRA;
        this.DA=DA;
    }
    public double calculateTotalSalary(){
        return basicSalary + HRA + DA + calculateBonus();
    }
}