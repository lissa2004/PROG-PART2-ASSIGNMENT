package roadconstructionapplication;

/**
 * Abstract class for Road Construction
 * @author Kamogelo Mathikge
 * Student Number: ST10270796
 */
public abstract class RoadsConstructed implements iRoadsConstructed {
    private String city;
    private int totalRoadsConstructed;
    
    // Constructor
    public RoadsConstructed(String city, int totalRoadsConstructed) {
        this.city = city;
        this.totalRoadsConstructed = totalRoadsConstructed;
    }
    
    // Get methods from interface
    @Override
    public String getCity() {
        return city;
    }
    
    @Override
    public int getTotalRoadsConstructed() {
        return totalRoadsConstructed;
    }
    
    // Abstract method for printing report
    public abstract void printRoadsConstructedReport();
}
