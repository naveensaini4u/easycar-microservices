package com.naveen.easycar_reservation.config;

import com.naveen.easycar_reservation.enums.RoleName;
import com.naveen.easycar_reservation.utils.RequireRole;
import com.naveen.easycar_reservation.utils.RoleUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.FORBIDDEN;

@Aspect
@Component
public class RoleAuthorizationAspect {

    private final HttpServletRequest request;

    public RoleAuthorizationAspect(HttpServletRequest request) {
        this.request = request;
    }

    @Before("@annotation(requireRole)")
    public void checkRole(
            JoinPoint joinPoint,
            RequireRole requireRole
    ) {

        List<String> userRoles = RoleUtils.extractRoles(request);

        boolean authorized = false;

        for (RoleName required : requireRole.value()) {
            if (userRoles.contains(required.name())) {
                authorized = true;
                break;
            }
        }

        if (!authorized) {
            throw new ResponseStatusException(FORBIDDEN, "Access Denied");
        }
    }
}
