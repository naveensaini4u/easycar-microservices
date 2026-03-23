package com.naveen.easycar_reservation.utils;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Arrays;
import java.util.List;

public class RoleUtils {

    public static List<String> extractRoles(HttpServletRequest request) {

        String rolesHeader  = request.getHeader("X-User-Roles");
        System.out.println("INCOMING ROLES: " + rolesHeader);
        if (rolesHeader == null || rolesHeader.isEmpty()) {
            return List.of();
        }

        return Arrays.stream(rolesHeader.split(","))
                .map(String::trim)
                .toList();
    }
}