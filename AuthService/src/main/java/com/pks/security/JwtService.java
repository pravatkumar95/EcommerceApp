package com.pks.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey getSignInKey(){

//        byte[] keyBytes=Decoders.BASE64.decode(secret);
//        return Keys.hmacShaKeyFor(keyBytes);
        return Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
    }


    private Claims extractAllClaims(String token) {
        return Jwts.parser()                      // ✅ new API
                .verifyWith(getSignInKey())       // ✅ replaces setSigningKey
                .build()
                .parseSignedClaims(token)         // ✅ replaces parseClaimsJws
                .getPayload();
    }

    public <T> T extractClaim(String token, Function<Claims,T> claimsResolver){
        Claims claims= extractAllClaims(token);
       return claimsResolver.apply(claims);
    }

    public boolean isTokenExpired(String token){

     return extractExpiration(token).before(new Date());

    }
    private Date extractExpiration(String token){
        return extractClaim(token,Claims::getExpiration);

    }
    public String extractUserName(String token){
        return extractClaim(token,Claims::getSubject);
    }
    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(),userDetails);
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
    
    public boolean isTokenValid(String token, UserDetails userDetails){
        String userName=extractUserName(token);
        return(userName.equals(userDetails.getUsername()) && !isTokenExpired(token));

        }

    }



}
