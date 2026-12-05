package com.example.springdemo;

import com.example.springdemo.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import static org.junit.jupiter.api.Assertions.*;


import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

public class JwtServiceTest {
    private static final String TEST_SECRET = "VGhpcy1pcy1hLXRlc3Qta2V5LW5vdC1mb3ItcHJvZC0=";

    private static final String ISSUER = "student-management-rest-api-test";

    private static final String AUDIENCE = "student-api-test";

    private JwtService jwtService;

    private UserDetails userDetails;

    private SecretKey signingKey;

    @BeforeEach
    void setUp(){

        jwtService = new JwtService(TEST_SECRET,900000L, ISSUER, AUDIENCE);


        userDetails = User.builder()
                .username("testuser")
                .password("testpassword")
                .roles("USER")
                .build();

        signingKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(TEST_SECRET));

    }

    // helper method
    private String createToken(
            String issuer,
            String audience,
            SecretKey key) {

        Instant now = Instant.now();

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuer(issuer)
                .audience().add(audience).and()
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(900)))
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    @Test
    void shouldGenerateToken()
    {
        String token = jwtService.generateToken(userDetails);
        assertNotNull(token);
        assertFalse(token.isBlank());
        assertEquals(3, token.split("\\.").length);
    }

    @Test
    void shouldValidateToken()
    {
        String token = jwtService.generateToken(userDetails);

        Claims claims = jwtService.validateToken(token);

        assertEquals("testuser",claims.getSubject());
        assertEquals(ISSUER, claims.getIssuer());
        assertTrue(claims.getAudience().contains(AUDIENCE));
        assertNotNull(claims.getIssuedAt());
        assertNotNull(claims.getExpiration());

        assertTrue(claims.getExpiration().after(claims.getIssuedAt()));

    }

    @Test
    void shouldRejectMalformedToken()
    {
        assertThrows(JwtException.class,()-> jwtService.validateToken("invalid-token"));
    }

    @Test
    void shouldExpiredToken()
    {
        Instant now = Instant.now();

        String expiredToken = Jwts.builder()
                .subject("testuser")
                .issuer(ISSUER)
                .audience().add(AUDIENCE).and()
                .issuedAt(Date.from(now.minusSeconds(120)))
                .expiration(Date.from(now.minusSeconds(60)))
                .signWith(signingKey, Jwts.SIG.HS256)
                .compact();


        assertThrows(ExpiredJwtException.class, ()-> jwtService.validateToken(expiredToken));

    }


    @Test
    void shouldRejectTokenSignedWithDifferentKey()
    {
        SecretKey differentKey = Jwts.SIG.HS256.key().build();

        String token = createToken(ISSUER, AUDIENCE, differentKey);

        assertThrows(JwtException.class, ()-> jwtService.validateToken(token));

    }

    @Test
    void shouldRejectIncorrectAudience()
    {
        String token = createToken(ISSUER, "incorrect-audience", signingKey);

        assertThrows(JwtException.class, ()-> jwtService.validateToken(token));
    }

    @Test
    void shouldRejectIncorrectIssuer()
    {
        String token = createToken("incorrecct-issuer", AUDIENCE, signingKey);

        assertThrows(JwtException.class, ()-> jwtService.validateToken(token));
    }

    @Test
    void voidShouldRejectTokenWithoutSubject()
    {
        String token = Jwts.builder()
                .issuer(ISSUER)
                .audience().add(AUDIENCE).and()
                .expiration(Date.from(Instant.now().plusSeconds(900)))
                .signWith(signingKey,Jwts.SIG.HS256)
                .compact();

        assertThrows(JwtException.class, ()-> jwtService.validateToken(token));
    }


    @Test
    void shouldRejectTokenWithoutExpiration()
    {
        String token = Jwts.builder()
                .subject("testuser")
                .issuer(ISSUER)
                .audience().add(AUDIENCE).and()
                .signWith(signingKey, Jwts.SIG.HS256)
                .compact();

        assertThrows(JwtException.class, ()-> jwtService.validateToken(token));
    }







}
