package w9;


/**
 * Write a description of class car1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class car1 extends vehicles1
{
    private int numberOfDoors;
    private String Fuel;
    private String type;
    
    public car1(int vehicleId, String brand, double BasePrice){
    super(vehicleId,brand,BasePrice);
    this.numberOfDoors=numberOfDoors;
    this.Fuel=Fuel;
    this.type=type;
    }
    public double calculateFinalPrice(){
    return super.BasePrice + super.calculateTax()+0.5;
    
    }
    
    
}