package com.example.oms.security;


import com.example.oms.DTOs.LoginDTO;
import com.example.oms.model.UserModel;
import com.example.oms.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.Date;

@Component
public class JWTutils {

    private String secret_key = "xdcghbnmnbvcxsdertyghbnmkjbvcderghjklkjnhbvcxfghjkjnbvcdfrtyujnbvghjmnbvg";
    private SecretKey my_secret_key = Keys.hmacShaKeyFor(secret_key.getBytes(StandardCharsets.UTF_8));
    public String buildToken(LoginDTO loginDTO){
        return Jwts.builder().signWith(my_secret_key).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).setSubject(loginDTO.getEmail()).compact();
    }

    public boolean validateToken(String token, UserModel userModel){
        String email = getSubject(token);
        Date exp = Jwts.parserBuilder().setSigningKey(my_secret_key).build().parseClaimsJws(token).getBody().getExpiration();
        if(email.matches(userModel.getEmail()) && exp.after(new Date())){
            return true;
        }
        return false;
    }

    public String getSubject(String token){
        String email = Jwts.parserBuilder().setSigningKey(my_secret_key).build().parseClaimsJws(token).getBody().getSubject();
        return email;
    }
}
