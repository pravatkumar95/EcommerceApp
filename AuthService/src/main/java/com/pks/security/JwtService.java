package com.pks.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private long expiration;


    private SecretKey getSignInKey(){
        return Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));

    }


    private String generateToken(HashMap<String,Object> claim,UserDetails userDetails) {

        return buildToken(claim,userDetails,expiration);
    }
    private String buildToken(Map<String,Object> extraClaim,UserDetails userDetails,long expiration) {
        return Jwts.builder().setClaims(extraClaim)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(getSignInKey())
                .compact();


    }




}
