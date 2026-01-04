package w9;


/**
 * Write a description of class scooter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scooter extends vehicle
{
    private boolean hasGears;
    
    public scooter(String brandName, int speed, boolean hasGears){
        super(brandName,speed);
        this.hasGears=hasGears;
    }
    
    public void scDisplay(){
        System.out.println("brand name of scooter " + super.brandName);
        System.out.println("speed of scooter " + super.speed);
        System.out.println("doors of scooter " + this.hasGears);
    }
}