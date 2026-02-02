// Name: Luyanda Ntombela
// Student Number: NTMLUY004
// CSC1016S Assignment 7 - Question 1

/**
 * Accessory - Represents a computer accessory
 * Extends Part class
 */
public class Accessory extends Part {
    
    
    public Accessory(String serialNumber, String manufacturer, String colour) {
        super(serialNumber, manufacturer, colour);
    }
    
    @Override
    public String toString() {
        return "Accessories: " + serialNumber + ", " + manufacturer + ", " + colour;
    }
}
