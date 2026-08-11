package com.example.weather_tracker.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class WeatherResponse {

    @JsonProperty("days")
    public List<Days> days;

    public WeatherResponse() {
    }

    public List<Days> getDays() {
        return days;
    }

    public void setDays(List<Days> days) {
        this.days = days;
    }

    public void printDays() {
        for (Days cd : this.days) {
            System.out.println(cd.toString());
        }
    }

    @Override
    public String toString() {
        return "WeatherResponse [days=" + days + "]";
    }

}
