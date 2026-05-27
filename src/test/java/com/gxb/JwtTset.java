package com.gxb;

import io.jsonwebtoken.Jwts;
import org.junit.jupiter.api.Test;

public class JwtTset {
    @Test
    public void testGenerateJwt(){
        String jwt = Jwts.builder()
                .claim("id", 1)
                .claim("name", "gxb")
                .signWith(io.jsonwebtoken.SignatureAlgorithm.HS256, "tlias")
                .compact();
        System.out.println(jwt);
    }
       @Test
public void testParseJwt(){
        String token="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwibmFtZSI6Imd4YiJ9.JBqb4YRWXmEn2NdkYMtYolqzNLE2XbuNLbiUpvSkIOk";
        Object id = Jwts.parser().setSigningKey("tlias").parseClaimsJws(token).getBody().get("name");
        System.out.println(id);
       }
}
