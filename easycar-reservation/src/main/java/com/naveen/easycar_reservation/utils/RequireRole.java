package com.naveen.easycar_reservation.utils;

import com.naveen.easycar_reservation.enums.RoleName;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequireRole {
    RoleName[] value();
}