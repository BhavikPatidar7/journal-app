package journalapp.schedular;

import journalapp.entity.JournalEntry;
import journalapp.entity.User;
import journalapp.enums.Sentiments;
import journalapp.reposetory.UserRepositoryImpl;
import journalapp.services.EmailService;
import journalapp.services.SentimentAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserSchedular {

    @Autowired
    private UserRepositoryImpl userRepository;
    @Autowired
    private SentimentAnalysisService sentimentAnalysisService;
    @Autowired
    private EmailService emailService;
    @Scheduled(cron = "0 0 12 * * SUN")
    public String FetchUserAndSendMail(){
        List<User> users = userRepository.getUserForSA();
        for(User user: users){
            List<Sentiments> sentiments = user.getJournalEntries().stream().filter(x -> x.getDate().isAfter(LocalDateTime.now().minusDays(7))).map(JournalEntry::getSentiment).collect(Collectors.toList());
            String sentiAnalysis = sentimentAnalysisService.getSentiment(sentiments);
            emailService.sendSimpleEmail(user.getEmail(), "Sentiment mail for last week", "Your mood on last week was: "+ sentiAnalysis);
        }
        return "ok";
    }
}
