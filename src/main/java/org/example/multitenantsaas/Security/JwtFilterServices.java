package org.example.multitenantsaas.Security;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.example.multitenantsaas.Entity.Users;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
@Service
public class JwtFilterServices {
private final String SECRET_KEY="21fgIs5U4LHuFIwfbnoJG+dJR3+Q4Bw+RJ7lJQU6Nhk=";
private SecretKey generateKey() {
        byte[] encoded = Base64.getEncoder().encode(SECRET_KEY.getBytes());
        return Keys.hmacShaKeyFor(encoded);
}
public String generateToken(Users users){
    Map<String, Object> claims = new HashMap<>();
    claims.put("roles",users.getRole());
    claims.put("tenantid",users.getTenant().getId());
return Jwts.builder()
        .claims(claims)
        .subject(users.getUsername())
        .signWith(generateKey())
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(new Date(System.currentTimeMillis()+50*10*1000))
        .compact();
}
    public String getusernamefromtoken(String authToken) {
        return extractclaims(authToken, Claims::getSubject);
    }
    private <T> T extractclaims(String authToken, Function<Claims,T> claimsresolver) {
    Claims claims = extractclaims(authToken);
    return claimsresolver.apply(claims);
    }
    private Claims extractclaims(String authToken) {
    return Jwts.
            parser()
            .verifyWith(generateKey())
           .build()
            .parseClaimsJws(authToken)
              .getBody();
    }
    public boolean Isvalid(CustomerUserDetials userDetails, String authToken) {
    String name=getusernamefromtoken(authToken);
    String us=userDetails.getUsername();
        return (userDetails.getUsername().equals(name) && !IsExpird(authToken) && validtenant(userDetails,authToken));
    }

    private boolean validtenant(CustomerUserDetials userDetails,String authToken) {
        return extractclaims(authToken).get("tenantid").toString().equals(userDetails.getUser().getTenant().getId().toString());
    }

    private boolean IsExpird(String authToken) {
    return getexpiration(authToken).before(new Date(System.currentTimeMillis()));    }

    private Date getexpiration(String authToken) {
     return  extractclaims(authToken,Claims::getExpiration);
    }
}
