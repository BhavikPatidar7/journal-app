package journalapp.services;

import journalapp.api.response.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherService {
    private static final String API = "4120b80070fb800640e634c09ed65f03";
    private static final String url = "http://api.weatherstack.com/current?access_key=" + API + "&query=";

    @Autowired
    private  RestTemplate restTemplate;

    public WeatherResponse getWeather(String city){
        ResponseEntity<WeatherResponse> response = restTemplate.exchange(url + city, HttpMethod.GET, null, WeatherResponse.class);
        return  response.getBody();
    }
}
