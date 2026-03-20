package com.api.jwt_token.security.jwt;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
@Slf4j
public class JwtProvider {

    @Value("${jwt_secret}")
    private String secretKey;

    @Value("${jwt_expire}")
    private long expire;

    private Key key(){
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    // sinh token
    public String generateAccessToken(String username){
        Date date = new Date();
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(date)
                .setExpiration(new Date(date.getTime() + expire ))
                .signWith(key(), SignatureAlgorithm.HS512)
                .compact();
    }

    public String generateRefreshToken(String username){
        Date date = new Date();
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(date)
                .setExpiration(new Date(date.getTime() + expire  * 7))
                .signWith(key(), SignatureAlgorithm.HS512)
                .compact();
    }

    // xác thực token
    public boolean validateToken(String token){
        try{
            Jwts.parser().setSigningKey(key()).build().parseClaimsJws(token);
            return true;
        }catch (MalformedJwtException e){
            log.error("Invalid token ",e.getMessage());
        }catch (ExpiredJwtException e){
            log.error("Expired token ",e.getMessage());
        }catch (UnsupportedJwtException e){
            log.error("Unsupported token ",e.getMessage());
        }catch (IllegalArgumentException e){
            log.error("Jwt key string invalid ",e.getMessage());
        }
        return false;
    }
    // giải mã token (username)
    public String getUsernameFromToken(String token){
        return Jwts.parser().setSigningKey(key()).build().parseClaimsJws(token).getBody().getSubject();
    }
}
