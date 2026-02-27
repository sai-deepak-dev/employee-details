
package com.example.employee_details.GenerateJwtToken;

import java.security.Key;
import java.security.NoSuchAlgorithmException;

import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class jwtservice {

     private String secretkey="";

        public jwtservice(){
            
			
			KeyGenerator keygen;
			try {
				keygen = KeyGenerator.getInstance("HmacSHA256");
			
			
			
				
			
			
            SecretKey sk = keygen.generateKey();
            secretkey=Base64.getEncoder().encodeToString(sk.getEncoded());

               System.out.println("Security" + secretkey);


              } catch (NoSuchAlgorithmException e) {
                 e.printStackTrace();
                 }

        }




	public  String generateToken(String username) {

              Map<String,Object> claims=new HashMap<>();


              return Jwts.builder()
                  .setClaims(claims)
                  .setSubject(username)
                  .setIssuedAt(new Date(System.currentTimeMillis()))
                  .setExpiration(new Date(System.currentTimeMillis() + TimeUnit.HOURS.toMillis(4) + TimeUnit.MINUTES.toMillis(30)))
                  
                  .signWith(getKey())
                  .compact();
    }

	private SecretKey getKey() {
	      
           byte[] keys =Decoders.BASE64.decode(secretkey);
           return Keys.hmacShaKeyFor(keys);


	}



     // Extract username from token
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Check if token is expired
    private boolean isTokenExpired(String token) {
        Date expiration = Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
    }

    // Validate token
    public boolean validateToken(String token, UserDetails userdetails) {
        String username=extractUsername(token);
        return username.equals(userdetails.getUsername()) && !isTokenExpired(token);
    }
}                  



	      
	

    

