package journalapp.dto;

import journalapp.enums.Sentiments;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JournalEntryDto {
    @NotEmpty
    private String title;
    @NotEmpty
    private String content;
    private Sentiments sentiment;
}
