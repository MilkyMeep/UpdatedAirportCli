package com.example.airportcli.model;

import java.util.List;

public class City {
    private Long id;
    private String name;
    private String state;
    private Integer population;
    private List<Airport> airports;
    
    public City() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public Integer getPopulation() { return population; }
    public void setPopulation(Integer population) { this.population = population; }
    public List<Airport> getAirports() { return airports; }
    public void setAirports(List<Airport> airports) { this.airports = airports; }
    
    @Override
    public String toString() {
        return String.format("%s, %s (Pop: %d)", name, state, population);
    }
}