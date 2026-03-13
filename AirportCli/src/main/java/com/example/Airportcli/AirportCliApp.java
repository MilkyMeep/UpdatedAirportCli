package com.example.airportcli;

import com.example.airportcli.model.*;
import com.example.airportcli.service.ApiClient;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class AirportCliApp {
    private final ApiClient apiClient;
    private final Scanner scanner;
    
    public AirportCliApp() {
        this.apiClient = new ApiClient();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("========================================");
        System.out.println("   AIRPORT MANAGEMENT SYSTEM CLI");
        System.out.println("========================================");
        
        while (true) {
            displayMenu();
            String choice = scanner.nextLine();
            
            try {
                switch (choice) {
                    case "1":
                        question1();
                        break;
                    case "2":
                        question2();
                        break;
                    case "3":
                        question3();
                        break;
                    case "4":
                        question4();
                        break;
                    case "5":
                        System.out.println("Goodbye!");
                        apiClient.close();
                        return;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (IOException e) {
                System.err.println("Error connecting to API: " + e.getMessage());
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    private void displayMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. What airports are there in each city?");
        System.out.println("2. What aircraft has each passenger flown on?");
        System.out.println("3. What airports do aircraft take off from and land at?");
        System.out.println("4. What airports have passengers used?");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }
    
    private void question1() throws IOException {
        System.out.println("\n=== AIRPORTS IN EACH CITY ===");
        List<City> cities = apiClient.getCitiesWithAirports();
        
        if (cities.isEmpty()) {
            System.out.println("No cities found. Please add cities to the API first.");
            return;
        }
        
        for (City city : cities) {
            System.out.println("\n" + city);
            if (city.getAirports() != null && !city.getAirports().isEmpty()) {
                for (Airport airport : city.getAirports()) {
                    System.out.println("  • " + airport);
                }
            } else {
                System.out.println("  No airports found for this city");
            }
        }
    }
    
    private void question2() throws IOException {
        System.out.println("\n=== AIRCRAFT EACH PASSENGER HAS FLOWN ON ===");
        List<Passenger> passengers = apiClient.getPassengersWithAircraft();
        
        if (passengers.isEmpty()) {
            System.out.println("No passengers found. Please add passengers to the API first.");
            return;
        }
        
        for (Passenger passenger : passengers) {
            System.out.println("\n" + passenger.getFullName() + 
                    " (City: " + (passenger.getCity() != null ? passenger.getCity().getName() : "Unknown") + ")");
            
            if (passenger.getAircraft() != null && !passenger.getAircraft().isEmpty()) {
                for (Aircraft aircraft : passenger.getAircraft()) {
                    System.out.println("  • " + aircraft);
                }
            } else {
                System.out.println("  No aircraft flown");
            }
        }
    }
    
    private void question3() throws IOException {
        System.out.println("\n=== AIRPORTS AIRCRAFT USE ===");
        List<Aircraft> aircraftList = apiClient.getAircraftWithAirports();
        
        if (aircraftList.isEmpty()) {
            System.out.println("No aircraft found. Please add aircraft to the API first.");
            return;
        }
        
        for (Aircraft aircraft : aircraftList) {
            System.out.println("\n" + aircraft);
            if (aircraft.getAirports() != null && !aircraft.getAirports().isEmpty()) {
                for (Airport airport : aircraft.getAirports()) {
                    System.out.println("  • " + airport + 
                            (airport.getCity() != null ? " (" + airport.getCity().getName() + ")" : ""));
                }
            } else {
                System.out.println("  No airports assigned");
            }
        }
    }
    
    private void question4() throws IOException {
        System.out.println("\n=== AIRPORTS PASSENGERS HAVE USED ===");
        List<Passenger> passengers = apiClient.getPassengersWithAirports();
        
        if (passengers.isEmpty()) {
            System.out.println("No passengers found. Please add passengers to the API first.");
            return;
        }
        
        for (Passenger passenger : passengers) {
            System.out.println("\n" + passenger.getFullName());
            
            if (passenger.getAircraft() != null && !passenger.getAircraft().isEmpty()) {
                for (Aircraft aircraft : passenger.getAircraft()) {
                    System.out.println("  Aircraft: " + aircraft);
                    if (aircraft.getAirports() != null && !aircraft.getAirports().isEmpty()) {
                        for (Airport airport : aircraft.getAirports()) {
                            System.out.println("    • " + airport);
                        }
                    }
                }
            } else {
                System.out.println("  No airports used");
            }
        }
    }
    
    public static void main(String[] args) {
        AirportCliApp app = new AirportCliApp();
        app.start();
    }
}