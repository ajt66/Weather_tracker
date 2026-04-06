package com.example.weather_tracker.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Days {

    @JsonProperty("datetime")
    private String datetime;

    @JsonProperty("datetimeEpoch")
    private long datetimeEpoch;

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

    @JsonProperty("precipcover")
    private double precipcover; // "precipcover" : 0.0,

    @JsonProperty("preciptype")
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<String> preciptype; // "preciptype" : ["rain"] or null

    @JsonProperty("snow")
    private double snow; // "snow" : 0.0,

    @JsonProperty("snowdepth")
    private double snowdepth; // "snowdepth" : 0.0,

    @JsonProperty("windgust")
    private double windgust; // "windgust" : 16.3,

    @JsonProperty("windspeed")
    private double windspeed; // "windspeed" : 6.7,

    @JsonProperty("winddir")
    private double winddir; // "winddir" : 290.7,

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

    @JsonProperty("sunriseEpoch")
    private long sunriseEpoch; // "sunriseEpoch" : 1772845803,

    @JsonProperty("sunset")
    private String sunset; // "sunset" : "18:24:44",

    @JsonProperty("sunsetEpoch")
    private long sunsetEpoch; // "sunsetEpoch" : 1772888084,

    @JsonProperty("moonphase")
    private double moonphase; // "moonphase" : 0.62,

    @JsonProperty("conditions")
    private String conditions; // "conditions" : "Clear",

    @JsonProperty("description")
    private String description; // "description" : "Clear conditions throughout the day.",

    @JsonProperty("icon")
    private String icon; // "icon" : "clear-day",

    @JsonProperty("stations")
    private List<String> stations; // "stations" : null,

    @JsonProperty("source")
    private String source; // "source" : "fcst"

    @Override
    public String toString() {
        return "datetime=" + datetime + "<br>datetimeEpoch=" + datetimeEpoch + "<br>tempmax=" + tempmax + "<br>tempmin="
                + tempmin + "<br>temp=" + temp + "<br>feelslikemax=" + feelslikemax + "<br>feelslikemin=" + feelslikemin
                + "<br>feelslike=" + feelslike + "<br>dew=" + dew + "<br>humidity=" + humidity + "<br>precip=" + precip
                + "<br>precipprob=" + precipprob + "<br>precipcover=" + precipcover + "<br>preciptype=" + preciptype
                + "<br>snow=" + snow + "<br>snowdepth=" + snowdepth + "<br>windgust=" + windgust + "<br>windspeed="
                + windspeed
                + "<br>winddir=" + winddir + "<br>pressure=" + pressure + "<br>cloudcover=" + cloudcover
                + "<br>visibility="
                + visibility + "<br>solarradiation=" + solarradiation + "<br>solarenergy=" + solarenergy
                + "<br>uvindex="
                + uvindex + "<br>severerisk=" + severerisk + "<br>sunrise=" + sunrise + "<br>sunriseEpoch="
                + sunriseEpoch
                + "<br>sunset=" + sunset + "<br>sunsetEpoch=" + sunsetEpoch + "<br>moonphase=" + moonphase
                + "<br>conditions="
                + "<br>description=" + description + "<br>icon=" + icon + "<br>preciptype=" + preciptype
                + "<br>stations="
                + stations
                + "<br>source=" + source + "<br>";
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public long getDatetimeEpoch() {
        return datetimeEpoch;
    }

    public void setDatetimeEpoch(long datetimeEpoch) {
        this.datetimeEpoch = datetimeEpoch;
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

    public double getPrecipcover() {
        return precipcover;
    }

    public void setPrecipcover(double precipcover) {
        this.precipcover = precipcover;
    }

    public List<String> getPreciptype() {
        return preciptype;
    }

    public void setPreciptype(List<String> preciptype) {
        this.preciptype = preciptype;
    }

    public String getPreciptypeFirst() {
        return (preciptype == null || preciptype.isEmpty()) ? null : preciptype.get(0);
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

    public double getWinddir() {
        return winddir;
    }

    public void setWinddir(double winddir) {
        this.winddir = winddir;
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

    public long getSunriseEpoch() {
        return sunriseEpoch;
    }

    public void setSunriseEpoch(long sunriseEpoch) {
        this.sunriseEpoch = sunriseEpoch;
    }

    public String getSunset() {
        return sunset;
    }

    public void setSunset(String sunset) {
        this.sunset = sunset;
    }

    public long getSunsetEpoch() {
        return sunsetEpoch;
    }

    public void setSunsetEpoch(long sunsetEpoch) {
        this.sunsetEpoch = sunsetEpoch;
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

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

}
