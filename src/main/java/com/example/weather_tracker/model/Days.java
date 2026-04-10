package com.example.weather_tracker.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Days {

    @JsonProperty("datetime")
    private String datetime;

    @JsonProperty("tempmax")
    private double tempmax;

    @JsonProperty("tempmin")
    private double tempmin; // "tempmin" : 76.7,

    @JsonProperty("temp")
    private double temp; // "temp" : 88.6,

    @JsonProperty("feelslikemax")
    private double feelslikemax; // "feelslikemax" : 95.7,

    @JsonProperty("feelslikemin")
    private double feelslikemin; // "feelslikemin" : 76.7,

    @JsonProperty("feelslike")
    private double feelslike; // "feelslike" : 85.4,

    @JsonProperty("dew")
    private double dew; // "dew" : 25.8,

    @JsonProperty("humidity")
    private double humidity; // "humidity" : 10.7,

    @JsonProperty("precip")
    private double precip; // "precip" : 0.0,

    @JsonProperty("precipprob")
    private double precipprob; // "precipprob" : 0.0,

    @JsonProperty("snow")
    private double snow; // "snow" : 0.0,

    @JsonProperty("snowdepth")
    private double snowdepth; // "snowdepth" : 0.0,

    @JsonProperty("windgust")
    private double windgust; // "windgust" : 16.3,

    @JsonProperty("windspeed")
    private double windspeed; // "windspeed" : 6.7,

    @JsonProperty("pressure")
    private double pressure; // "pressure" : 1007.3,

    @JsonProperty("cloudcover")
    private double cloudcover; // "cloudcover" : 1.6,

    @JsonProperty("visibility")
    private double visibility; // "visibility" : 15.0,

    @JsonProperty("solarradiation")
    private double solarradiation; // "solarradiation" : 240.1,

    @JsonProperty("solarenergy")
    private double solarenergy; // "solarenergy" : 20.9,

    @JsonProperty("uvindex")
    private double uvindex; // "uvindex" : 8.0,

    @JsonProperty("severerisk")
    private double severerisk; // "severerisk" : 10.0,

    @JsonProperty("sunrise")
    private String sunrise; // "sunrise" : "06:40:03",

    @JsonProperty("sunset")
    private String sunset; // "sunset" : "18:24:44",

    @JsonProperty("moonphase")
    private double moonphase; // "moonphase" : 0.62,

    @JsonProperty("conditions")
    private String conditions; // "conditions" : "Clear",

    @JsonProperty("description")
    private String description; // "description" : "Clear conditions throughout the day.",

    @Override
    public String toString() {
        return "datetime=" + datetime + "<br>tempmax=" + tempmax + "<br>tempmin=" + tempmin + "<br>temp=" + temp
                + "<br>feelslikemax=" + feelslikemax + "<br>feelslikemin=" + feelslikemin
                + "<br>feelslike=" + feelslike + "<br>dew=" + dew + "<br>humidity=" + humidity + "<br>precip=" + precip
                + "<br>precipprob=" + precipprob + "<br>snow=" + snow + "<br>snowdepth=" + snowdepth + "<br>windgust="
                + windgust + "<br>windspeed="
                + windspeed + "<br>pressure=" + pressure + "<br>cloudcover=" + cloudcover + "<br>visibility="
                + visibility + "<br>solarradiation=" + solarradiation + "<br>solarenergy=" + solarenergy
                + "<br>uvindex=" + uvindex + "<br>severerisk=" + severerisk + "<br>sunrise=" + sunrise + "<br>sunset="
                + sunset + "<br>moonphase=" + moonphase
                + "<br>conditions=" + "<br>description=" + description + "<br>";
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public double getTempmax() {
        return tempmax;
    }

    public void setTempmax(double tempmax) {
        this.tempmax = tempmax;
    }

    public double getTempmin() {
        return tempmin;
    }

    public void setTempmin(double tempmin) {
        this.tempmin = tempmin;
    }

    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }

    public double getFeelslikemax() {
        return feelslikemax;
    }

    public void setFeelslikemax(double feelslikemax) {
        this.feelslikemax = feelslikemax;
    }

    public double getFeelslikemin() {
        return feelslikemin;
    }

    public void setFeelslikemin(double feelslikemin) {
        this.feelslikemin = feelslikemin;
    }

    public double getFeelslike() {
        return feelslike;
    }

    public void setFeelslike(double feelslike) {
        this.feelslike = feelslike;
    }

    public double getDew() {
        return dew;
    }

    public void setDew(double dew) {
        this.dew = dew;
    }

    public double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public double getPrecip() {
        return precip;
    }

    public void setPrecip(double precip) {
        this.precip = precip;
    }

    public double getPrecipprob() {
        return precipprob;
    }

    public void setPrecipprob(double precipprob) {
        this.precipprob = precipprob;
    }

    public double getSnow() {
        return snow;
    }

    public void setSnow(double snow) {
        this.snow = snow;
    }

    public double getSnowdepth() {
        return snowdepth;
    }

    public void setSnowdepth(double snowdepth) {
        this.snowdepth = snowdepth;
    }

    public double getWindgust() {
        return windgust;
    }

    public void setWindgust(double windgust) {
        this.windgust = windgust;
    }

    public double getWindspeed() {
        return windspeed;
    }

    public void setWindspeed(double windspeed) {
        this.windspeed = windspeed;
    }

    public double getPressure() {
        return pressure;
    }

    public void setPressure(double pressure) {
        this.pressure = pressure;
    }

    public double getCloudcover() {
        return cloudcover;
    }

    public void setCloudcover(double cloudcover) {
        this.cloudcover = cloudcover;
    }

    public double getVisibility() {
        return visibility;
    }

    public void setVisibility(double visibility) {
        this.visibility = visibility;
    }

    public double getSolarradiation() {
        return solarradiation;
    }

    public void setSolarradiation(double solarradiation) {
        this.solarradiation = solarradiation;
    }

    public double getSolarenergy() {
        return solarenergy;
    }

    public void setSolarenergy(double solarenergy) {
        this.solarenergy = solarenergy;
    }

    public double getUvindex() {
        return uvindex;
    }

    public void setUvindex(double uvindex) {
        this.uvindex = uvindex;
    }

    public double getSevererisk() {
        return severerisk;
    }

    public void setSevererisk(double severerisk) {
        this.severerisk = severerisk;
    }

    public String getSunrise() {
        return sunrise;
    }

    public void setSunrise(String sunrise) {
        this.sunrise = sunrise;
    }

    public String getSunset() {
        return sunset;
    }

    public void setSunset(String sunset) {
        this.sunset = sunset;
    }

    public double getMoonphase() {
        return moonphase;
    }

    public void setMoonphase(double moonphase) {
        this.moonphase = moonphase;
    }

    public String getConditions() {
        return conditions;
    }

    public void setConditions(String conditions) {
        this.conditions = conditions;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
