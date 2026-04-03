package com.jwt.oauth.config.jwtAuth;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import com.jwt.oauth.config.user.UserInfoConfig;
import com.jwt.oauth.repo.UserInfoRepo;

import java.time.Instant;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class JwtTokenUtils {

    public String getUserName(Jwt jwtToken){
        return jwtToken.getSubject();
    }

    public boolean isTokenValid(Jwt jwtToken, UserDetails userDetails){
        final String userName = getUserName(jwtToken);
        boolean isTokenExpired = getIfTokenIsExpired(jwtToken);
        boolean isTokenUserSameAsDatabase = userName.equals(userDetails.getUsername());
        return !isTokenExpired  && isTokenUserSameAsDatabase;
    }

    private boolean getIfTokenIsExpired(Jwt jwtToken) {
        return Objects.requireNonNull(jwtToken.getExpiresAt()).isBefore(Instant.now());
    }

    private final UserInfoRepo useruserInfoRepo;
    public UserDetails userDetails(String employeeCode){
        return useruserInfoRepo
                .findByEmployeeCode(employeeCode)
                .map(UserInfoConfig::new)
                .orElseThrow(()-> new UsernameNotFoundException("employee code : "+employeeCode+" does not exist"));
    }
}
