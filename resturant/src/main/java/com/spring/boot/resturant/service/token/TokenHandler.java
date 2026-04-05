package com.spring.boot.resturant.service.token;

import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.helper.JwtToken;
import com.spring.boot.resturant.dto.RoleDto;
import com.spring.boot.resturant.service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Date;
import java.util.Objects;

// TODO create token
// TODO validate token

@Component
public class TokenHandler {

    private String secretKey;
    private Duration time;

    private JwtBuilder jwtBuilder;
    private JwtParser jwtParser;

    @Autowired
    private UserService userService;

    public TokenHandler(JwtToken jwtToken){
        this.secretKey = jwtToken.getSecret();
        this.time = jwtToken.getTime();
        Key key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        jwtBuilder = Jwts.builder().signWith(key);
        jwtParser = Jwts.parserBuilder().setSigningKey(key).build();
    }

    public String createToken(UserDto userDto){
        Date issueDate = new Date();
        Date expirationDate =  Date.from(issueDate.toInstant().plus(time));

        jwtBuilder.setSubject(userDto.getUsername());
        jwtBuilder.setIssuedAt(issueDate);
        jwtBuilder.setExpiration(expirationDate);
        // only store lightweight info
        jwtBuilder.claim("userId", userDto.getId());
        jwtBuilder.claim("roles", userDto.getRoles().stream().map(RoleDto::getId).toList());


        return jwtBuilder.compact();
    }

    public UserDto validateToken(String token) {
        if (jwtParser.isSigned(token)) {
            Claims claims = jwtParser.parseClaimsJws(token).getBody();
            String userName = claims.getSubject();
            Date issueDate = claims.getIssuedAt();
            Date expirationDate = claims.getExpiration();

            UserDto userDto = userService.getUserByUserName(userName);
            boolean isValidToken = Objects.nonNull(userDto)
                    && expirationDate.after(new Date())
                    && issueDate.before(expirationDate);

            if (!isValidToken) {
                return null;
            }
            return userDto;
        }

        return null;
    }
}
