package com.example.weather_tracker.controller;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

import com.example.weather_tracker.model.WeatherResponse;
import com.example.weather_tracker.service.WeatherTrackerService;

@Controller
public class WeatherTrackerController {

	private final WeatherTrackerService wtService;

	@Autowired
	public WeatherTrackerController(WeatherTrackerService wtService) {
		this.wtService = wtService;
	}

	@GetMapping("/")
	public String show() {
		return "index";
	}

	@PostMapping(path = "/dynamic dates", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public String dynamicdatesmethod(@RequestParam("dyndates") String dyndatesval,
			@RequestParam("locationval") String locationvalue,
			@RequestParam("tempselect") String unitGroup, Model model) {
		String apiurl = "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/";
		try {
			WeatherResponse result = wtService.dynamicAPICall(apiurl, locationvalue, dyndatesval, unitGroup);
			model.addAttribute("DynDays", result.getDays());
			return "index";
		} catch (Exception e) {
			model.addAttribute("error", "Could not fetch weather data: " + e.getMessage());
		}
		return "index";
	}

	@PostMapping(path = "/custom", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public String customMethod(@RequestParam("locationval") String locationvalue,
			@RequestParam("tempselect") String unitGroup,
			@RequestParam("date1val") String date1value, @RequestParam("date2val") String date2value, Model model) {
		String apiurl = "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/";
		try {
			WeatherResponse result = wtService.customAPICall(apiurl, locationvalue, date1value, date2value,
					unitGroup);
			model.addAttribute("CustomDays", result.getDays());
			return "index";
		} catch (Exception e) {
			model.addAttribute("error", "Could not fetch weather data: " + e.getMessage());
		}
		return "index";
	}
}