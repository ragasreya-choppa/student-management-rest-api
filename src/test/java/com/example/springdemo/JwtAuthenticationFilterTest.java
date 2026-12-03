package com.example.springdemo;

import com.example.springdemo.security.JwtAuthenticationFilter;
import com.example.springdemo.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.AuthenticationEntryPoint;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JwtAuthenticationFilterTest
{
    // add required objects
    @Mock
    private JwtService jwtService;

    @Mock
    private UserDetailsService userDetailsService;

    @Mock
    private AuthenticationEntryPoint authenticationEntryPoint;

    @Mock
    private FilterChain filterChain;

    @Mock
    private Claims claims;

    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private MockHttpServletRequest request;

    private MockHttpServletResponse response;

    private UserDetails userDetails;


    // initialize objects using @BeforeEach
    @BeforeEach
    void setup()
    {
        SecurityContextHolder.clearContext();
        this.jwtAuthenticationFilter = new JwtAuthenticationFilter(jwtService, userDetailsService, authenticationEntryPoint);

        request = new MockHttpServletRequest();
        request.setMethod("/GET");
        request.setRequestURI("/students");
        request.setServletPath("/students");

        response = new MockHttpServletResponse();

        userDetails = User.builder()
                .username("testuser")
                .password("password")
                .roles("USER")
                .build();
    }

    // clean up security context using @AfterEach
    @AfterEach
    void tearDown()
    {
        SecurityContextHolder.clearContext();
    }


    // test case - request without authorization header
//    If an incoming request does not contain an Authorization header, JWT filter should not attempt to validate a token.
//    It should allow the request to continue through the filter chain.
    @Test
    void shouldContinueFilterChainWhenAuthorizationIsMissing() throws Exception
    {
        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        assertNull(SecurityContextHolder.getContext().getAuthentication());

        verify(filterChain).doFilter(request, response);

        verifyNoInteractions(jwtService, userDetailsService, authenticationEntryPoint);
    }


    //test case - authorization does not contain Bearer token
    //If the Authorization header contains a different authentication scheme, JWT filter should ignore it.
    @Test
    void shouldContinueFilterChainWhenHeaderIsNotBearer() throws Exception
    {
        request.addHeader("Authorization", "dummy-credentials");

        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        assertNull(SecurityContextHolder.getContext().getAuthentication());

        verify(filterChain).doFilter(request, response);

        verifyNoInteractions(jwtService, userDetailsService, authenticationEntryPoint);

    }

    // test case - valid JWT token
    // When a valid JWT is received, the filter should validate the token, extract the username, retrieve user details,
    // create an authenticated object, store it in SecurityContextHolder and continue the filter chain.
    @Test
    void shouldAuthenticateWhenTokenIsValid() throws Exception
    {
        //Arrange
        request.addHeader("Authorization", "Bearer valid-token");

        when(jwtService.validateToken("valid-token")).thenReturn(claims);

        when(claims.getSubject()).thenReturn("testuser");

        when(userDetailsService.loadUserByUsername("testuser")).thenReturn(userDetails);

        //Act
        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        //Assert
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNotNull(authentication);
        assertTrue(authentication.isAuthenticated());
        assertEquals("testuser", authentication.getName());
        assertTrue(authentication.getAuthorities().stream().anyMatch(authority-> authority.getAuthority().equals("ROLE_USER")));

        verify(jwtService).validateToken("valid-token");

        verify(userDetailsService).loadUserByUsername("testuser");

        verify(filterChain).doFilter(request, response);

        verifyNoInteractions(authenticationEntryPoint);

    }

    // test case - Invalid JWT token
    //If JWT validation throws an exception,
    // filter should clear the security context, invoke the authentication entry point and stop request processing.
    @Test
    void shouldRejectWhenTokenIsInvalid() throws Exception
    {
        //Arrange
        request.addHeader("Authorization", "Bearer invalid-token");

        when(jwtService.validateToken("invalid-token")).thenThrow(new JwtException("Invalid token"));

        //Act
        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        //Assert
        assertNull(SecurityContextHolder.getContext().getAuthentication());

        verify(authenticationEntryPoint).commence(eq(request),eq(response), any(BadCredentialsException.class));

        verifyNoInteractions(filterChain, userDetailsService);
    }


    // test case - Expired JWT token
    // If JWT validation throws an ExpiredJwtException, filter should reject the request.
    @Test
    void shouldRejectWhenTokenIsExpired() throws Exception
    {
        //Arrange
        request.addHeader("Authorization", "Bearer expired-token");

        ExpiredJwtException expiredException = mock(ExpiredJwtException.class);

        //Act
        when(jwtService.validateToken("expired-token")).thenThrow(expiredException);

        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        //Assert
        assertNull(SecurityContextHolder.getContext().getAuthentication());

        verify(authenticationEntryPoint).commence(eq(request), eq(response), any(BadCredentialsException.class));

        verifyNoInteractions(filterChain, userDetailsService);

    }

    // test case - user does not exists
    // Even if the JWT is valid, the user associated with that token might have been deleted from database.
    //The filter should reject authentication.
    @Test
    void shouldRejectWhenUserDoesNotExists() throws Exception
    {
        //Arrange
        request.addHeader("Authorization", "Bearer valid-token");

        when(jwtService.validateToken("valid-token")).thenReturn(claims);

        when(claims.getSubject()).thenReturn("unknownuser");

        when(userDetailsService.loadUserByUsername("unknownuser")).thenThrow(new UsernameNotFoundException("User Not Found"));

        //Act
        jwtAuthenticationFilter.doFilter(request, response,filterChain);

        //Assert
        assertNull(SecurityContextHolder.getContext().getAuthentication());

        verify(authenticationEntryPoint).commence(eq(request), eq(response), any(BadCredentialsException.class));

        verifyNoInteractions(filterChain);
    }

    // test case - disabled user account
    // A valid JWT should not allow a disabled user to access protected resources.
    @Test
    void shouldRejectWhenUserIsDisabled() throws Exception
    {
        //Arrange
        request.addHeader("Authorization", "Bearer valid-token");
        UserDetails disabledUser = User.builder()
                .username("testuser")
                .password("testpassword")
                .roles("USER")
                .disabled(true)
                .build();
        when(jwtService.validateToken("valid-token")).thenReturn(claims);

        when(claims.getSubject()).thenReturn("testuser");

        when(userDetailsService.loadUserByUsername("testuser")).thenReturn(disabledUser);

        //Act
        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        //Assert
        assertNull(SecurityContextHolder.getContext().getAuthentication());

        verify(authenticationEntryPoint).commence(eq(request), eq(response), any(BadCredentialsException.class));

        verifyNoInteractions(filterChain);

    }

    // test case- authentication already exists
    //If authentication already exists in SecurityContextHolder and
    // the incoming token and account pass validation,
    // our filter should not unnecessarily replace the existing authentication object.

    @Test
    void shouldNotOverwriteExistingAuthentication() throws Exception
    {
        //Arrange
        request.addHeader("Authorization", "Bearer valid-token");
        Authentication existingAuthentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(existingAuthentication);

        //Act
        when(jwtService.validateToken("valid-token")).thenReturn(claims);
        when(claims.getSubject()).thenReturn("testuser");
        when(userDetailsService.loadUserByUsername("testuser")).thenReturn(userDetails);
        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        //Assert
        assertSame(existingAuthentication, SecurityContextHolder.getContext().getAuthentication());

        verify(filterChain).doFilter(request, response);

        verifyNoInteractions(authenticationEntryPoint);
    }

    // test case - skip JWT filter for Login endpoint
//    When a client sends a POST request to /auth/login, JWT authentication filter should skip its token validation logic.
//The user is attempting to obtain a token, so they are not required to already possess one.
    @Test
    void shouldSkipFilterForLoginEndpoint() throws Exception
    {
        request.setMethod("POST");
        request.setRequestURI("/auth/login");
        request.setServletPath("/auth/login");
        request.addHeader("Authorization", "Bearer invalid-token");
        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        assertNull(SecurityContextHolder.getContext().getAuthentication());

        verify(filterChain).doFilter(request, response);
        // debugging
        System.out.println("HTTP METHOD: " + request.getMethod());
        System.out.println("REQUEST URI: " + request.getRequestURI());
        System.out.println("SERVLET PATH: " + request.getServletPath());
        verifyNoInteractions(jwtService, userDetailsService, authenticationEntryPoint);
    }

}

