package journalapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    @NotEmpty
    @Schema(description = "enter username")
    private String userName;
    @NotEmpty
    private String password;
    private String email;
    private boolean sentimentAnalysis;

}
