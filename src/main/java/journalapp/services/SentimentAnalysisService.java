package journalapp.services;

import journalapp.enums.Sentiments;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SentimentAnalysisService {
    public String getSentiment(List<Sentiments> sentiments){
        HashMap<String, Integer> freq = new HashMap<>();
        for(Sentiments sentiment: sentiments){
            if(sentiment != null){
                freq.put(sentiment.toString(), freq.getOrDefault(sentiment.toString(), 0)+1);
            }
        }
        int count  = 0;
        String max = null;
        for(Map.Entry<String, Integer> entry: freq.entrySet()){
            if(entry.getValue() > count){
                count = entry.getValue();
                max = entry.getKey();
            }
        }
        return max;
    }
}
