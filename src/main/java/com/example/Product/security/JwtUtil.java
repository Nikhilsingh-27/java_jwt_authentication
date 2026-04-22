package com.example.Product.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.function.Function;

@Component
public class JwtUtil {

    //generate secrete key
    private static String secretkey;
    JwtUtil(){
        SecureRandom random = new SecureRandom();
        byte[]key = new byte[32];
        secretkey = Base64.getEncoder().encodeToString(key);
    }
    private Key getSignedkey(){
        byte[] keyBytes = Decoders.BASE64.decode(secretkey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    //generate token logic (payload : username , roles, start time, expiry time,signature)
    public String generateToken(String username, List<String> roles){
        return Jwts.builder()
                .setSubject(username)
                .claim("roles",roles)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*5))
                .signWith(getSignedkey(), SignatureAlgorithm.HS256)
                .compact();
    }


    public Boolean vaildToken(String token,String username){
        return (extractUsername(token).equals(username) && !isToeknExpired(token));
    }
    public String extractUsername(String token){
        return extractClaim(token,Claims::getSubject);
    }
    public Date extractExpiration(String token){
        return extractClaim(token,Claims::getExpiration);
    }
    public Boolean isToeknExpired(String token){
        return extractExpiration(token).before(new Date());
    }
    public List<String> extractrole(String token){
        return extractClaim(token,claims ->claims.get("roles",List.class));
    }

    //from token extract the user details or payload set during creating token
    public <T> T extractClaim(String token, Function<Claims,T>claimsResolver){
        final Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignedkey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claimsResolver.apply(claims);
    }
}
