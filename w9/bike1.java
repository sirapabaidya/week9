package w9;


/**
 * Write a description of class bike1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bike1 extends vehicles1
{
    private int engineCapacity;
    
    public bike1(int vehicleId, String brand, double basePrice, int engineCapacity)
    {
        super(vehicleId, brand, basePrice);
        this.engineCapacity= engineCapacity;
    }
    
    public double calculateFinalPrice()
    {
        return super.BasePrice+ super.calculateTax();
    }
    public void displayBikeDetails()
    {
        super.displayVehicleInfo();
        System.out.println("The fuel type is : "+ this.engineCapacity);
    }
}