package journalapp.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import journalapp.api.response.WeatherResponse;
import journalapp.services.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("weather")
@Tag(name = "Weather Api")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;
    @GetMapping("/current")
    public ResponseEntity<?> getWeather(){
        WeatherResponse response = weatherService.getWeather("Indore");

        if(response != null){
            return new ResponseEntity<>("feels Like: " + response.getCurrent().getFeelsLike(), HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
