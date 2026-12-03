package journalapp.services;

import journalapp.api.response.WeatherResponse;
import journalapp.cache.AppCache;
import journalapp.constants.PlaceHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component

public class WeatherService {
    @Value("${weather.api_key}")
    private String API;
//    private static final String url = "http://api.weatherstack.com/current?access_key=<API_KEY>&query=";

    @Autowired
    private  RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    public WeatherResponse getWeather(String city){
        String url = appCache.appCache.get(AppCache.keys.WEATHER_API.toString());
        String finalUrl = url.replace(PlaceHolder.API_KEY, API);
        ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalUrl + city, HttpMethod.GET, null, WeatherResponse.class);
        return  response.getBody();
    }
}
