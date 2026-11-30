package com.example.springboot2;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private float temperature;
    private LocalDateTime date;

    @OneToMany
    @JoinColumn(name = "location_id")
    private Location location;

    public Weather(){}

    public Weather(float temperature, LocalDateTime date){
        this.temperature = temperature;
        this.date = date;
    }

    public int getId(){
        return this.id;
    }

    public void setTemperature(float temperature){
        this.temperature = temperature;
    }

    public float getTemperature(){
        return this.temperature;
    }

    public void setDate(LocalDateTime date){
        this.date = date;
    }

    public LocalDateTime getDate(){
        return this.date;
    }
    public Location getLocation(){
        return this.location;
    }
}
