package com.food.app.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class Jwtutil {
	private final String SECRET = "kvfvsdihbvkasjbncx";
	private final long EXPIRATION = 1000 * 60 * 60;
	private final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

	public String generateToken(String eMail) {
		return Jwts.builder().setSubject(eMail).setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
				.signWith(SECRET_KEY, SignatureAlgorithm.HS256).compact();
	}

	public boolean validateToken(String Token) {
		try {
			Jwts.parserBuilder().build().parseClaimsJwt(Token).getBody().getSubject();
			return true;
		} catch (JwtException exception) {
			return false;
		}
	}
}
