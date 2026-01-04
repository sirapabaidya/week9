package w9;


/**
 * Write a description of class vehicles1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class vehicles1
{
    protected int vehicleId;
    protected String brand;
    protected double BasePrice;
    
    public vehicles1(int vehicleId, String brand, double BasePrice){
    this.vehicleId=vehicleId;
    this.brand= brand;
    this.BasePrice=BasePrice;
    }
    public void displayVehicleInfo()
    {
    System.out.println("the vehicleId is: " + this.vehicleId);
    System.out.println("the brand is: " + this.brand);
    System.out.println("the BasePrice is: " + this.BasePrice);
    }
    
    public double calculateTax(){
    return 0.10* this.BasePrice;
    }
    
}