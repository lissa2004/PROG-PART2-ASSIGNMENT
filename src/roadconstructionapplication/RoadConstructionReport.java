/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package roadconstructionapplication;

/**
 * 
 * @author Kamogelo Mathikge
 * Student Number: ST10270796
 */
public class RoadConstructionReport extends RoadsConstructed {
    
    // Constructor
    public RoadConstructionReport(String city, int totalRoadsConstructed) {
        super(city, totalRoadsConstructed);
    }
    
    // Implement the abstract method
    @Override
    public void printRoadsConstructedReport() {
        System.out.println("ROAD CONSTRUCTION REPORT");
        System.out.println("****************************************");
        System.out.println("CITY: " + getCity());
        System.out.println("ROADS CONSTRUCTED: " + getTotalRoadsConstructed());
        System.out.println("****************************************");
    }
}