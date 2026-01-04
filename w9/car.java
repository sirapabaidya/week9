package w9;


/**
 * Write a description of class car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class car extends vehicle
{
    private int doors;
    
    public car(String brandName, int speed, int doors)
    {
        super(brandName,speed); //calling parent constructor
        this.doors=doors;
    }
    
    public void carDisplay()
    {
        System.out.println("brand name of car " + super.brandName);
        System.out.println("speed of car " + super.speed);
        System.out.println("doors of car " + this.doors);
    }
}