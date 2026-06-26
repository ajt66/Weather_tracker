# Weather tracker

A Weather tracker to display weather forecasts from a range of pre-selected options for a specific day or a range of days.

---

# Usage

* Lets the user select the dynamic dates(eg. 15 days, today, tomorrow, etc) or a custom range of dates
  for a user specified location.
* displays the weather data in tabular format.

---

## Tech Stack

* Backend
  * Java 21
  * [Maven](https://maven.apache.org/) - Dependency management
  * [Spring Boot](https://spring.io) - Framework
  * Spring WebFlux - Spring Boot dependency for reactive programming
  * [Visual Crossing](https://www.visualcrossing.com/) - API used for displaying the weather data.

* Frontend
  * Html
  * CSS
  * Javascipt

---

# Pre-Requisites

* Java 21
* Maven 3.5.14 or higher
* Internet connection and a browser

---

# Jar Assembly

Run the following command in your terminal to assemble the jar file for the application

```sh
./mvnw clean package
```
or
```sh
mvn clean package
```

---

# Starting the program

## through jar file

Run the following command after assembling the jar file in your terminal

```sh
java -jar target/weather_tracker-0.0.1-SNAPSHOT.jar
```

Then open your browser and go to the following url

```sh
http://localhost:8080/
```

This will open the webapp where the users can select the desired option for the weather forecast.

## Through Maven/Maven wrapper

Run the following command in your terminal to assemble the jar file for the application

```sh
./mvnw spring-boot:run
```
or
```sh
mvn spring-boot:run
```

Then open your browser and go to the following url

```sh
http://localhost:8080/
```

This will open the webapp where the users can select the desired option for the weather forecast.

