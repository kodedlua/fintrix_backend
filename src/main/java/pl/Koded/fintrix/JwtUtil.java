package pl.Koded.fintrix;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import pl.Koded.fintrix.exception.UserLoginException;

import java.util.Date;

public class JwtUtil {

    private static final String SECRET_KEY = "murzynytancujom1234567CWELCWEL38ufhasjfgasfgyu7ga78w8";
    private static final long EXPIRATION_DATE = 86400000;

    public static String generateToken(Long userId, String username) {
        return Jwts.builder()
                .claim("userId", userId)
                .claim("username", username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_DATE))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public static Claims validateToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    public static String extractToken(String authHeader) {
        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new UserLoginException("Invalid token");
        }
        return authHeader.substring(7);
    }

}
