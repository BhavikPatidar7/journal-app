package journalapp.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;

@Component
public class JwtUtil {


//    private final String SECRET_KEY = "TaK+HaV^uvCHEFsEVfypW#7g9^k*Z8$V";
    @Value("${jwt.secret_key}")
    private String SECRET_KEY;

    private SecretKey getSignInKey(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser().
                verifyWith(getSignInKey()).
                build().
                parseSignedClaims(token).
                getPayload();
    }

    public String extractUserName(String token){
        return extractAllClaims(token).getSubject();
    }

    private Date extractExpiration(String token){
        return extractAllClaims(token).getExpiration();
    }

    private Boolean isTokenExpire(String token){
        return extractExpiration(token).before(new Date());
    }

    public String generateToken(String userName){
        HashMap<String, Object> claim = new HashMap<>();
        return createToken(userName, claim);
    }

    private String createToken(String subject, HashMap<String, Object> claims){
        return Jwts.builder().
                claims(claims).
                subject(subject).
                header().empty().add("typ", "jwt").
                and().
                issuedAt(new Date(System.currentTimeMillis())).
                expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).
                signWith(getSignInKey()).
                compact();
    }

    public Boolean isValidate(String token){
        return !isTokenExpire(token);
    }
}
