package com.spring.boot.resturant.config.filters;
import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.service.token.TokenHandler;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class AuthFilter extends OncePerRequestFilter {

    private TokenHandler tokenHandler;

    public AuthFilter(TokenHandler tokenHandler) {
        this.tokenHandler = tokenHandler;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       String token =  request.getHeader("Authorization");
       if(Objects.isNull(token) || !token.startsWith("Bearer")){
           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
           return;
       }
       token = token.substring(7);
       UserDto userDto = tokenHandler.validateToken(token);

       if (Objects.isNull(userDto)){
           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
           return;
       }
        List<SimpleGrantedAuthority> roles = getAuthorities(userDto);
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
            new UsernamePasswordAuthenticationToken(userDto.getUsername(),userDto.getPassword(),roles);

        SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        filterChain.doFilter(request,response);
    }

    private List<SimpleGrantedAuthority> getAuthorities(UserDto userDto) {
        return userDto.getRoles().stream().map(roleDto ->
                new SimpleGrantedAuthority("ROLE_" + roleDto.getCode().toString())).collect(Collectors.toList());
    }


    //shouldNotFilter False -> Filter
    //shouldNotFilter True  -> Not Filter
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        if(request.getRequestURI().contains("login")
                || request.getRequestURI().contains("signup")
                || request.getRequestURI().contains("swagger-ui")
                || request.getRequestURI().contains("v3")
        ){
            return true;
        }
        return false;
    }
}
