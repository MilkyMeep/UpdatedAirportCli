package com.example.airportcli.model;

import java.util.List;

public class Aircraft {
    private Long id;
    private String type;
    private String airlineName;
    private Integer numberOfPassengers;
    private List<Airport> airports;
    
    public Aircraft() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }
    public Integer getNumberOfPassengers() { return numberOfPassengers; }
    public void setNumberOfPassengers(Integer numberOfPassengers) { this.numberOfPassengers = numberOfPassengers; }
    public List<Airport> getAirports() { return airports; }
    public void setAirports(List<Airport> airports) { this.airports = airports; }
    
    @Override
    public String toString() {
        return String.format("%s %s", airlineName, type);
    }
}