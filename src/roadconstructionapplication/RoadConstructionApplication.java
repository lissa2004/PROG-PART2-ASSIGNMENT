/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package roadconstructionapplication;

import java.util.Scanner;

/**
 * Main application for Road Construction Report
 * @author Kamogelo Mathikge
 * Student Number: ST10270796
 */
public class RoadConstructionApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get user input
        System.out.print("Enter the city for road construction: ");
        String city = scanner.nextLine();
        
        System.out.print("Enter the total road construction for " + city + ": ");
        int roadsConstructed = scanner.nextInt();
        
        // Create RoadConstructionReport instance
        RoadConstructionReport report = new RoadConstructionReport(city, roadsConstructed);
        
        // Print the report
        System.out.println(); // Empty line for better formatting
        report.printRoadsConstructedReport();
        
        System.out.println("\nEND OF PAPER");
        
        scanner.close();
    } 
}