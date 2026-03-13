package com.naveen.easycar_inventory.utils;
import com.naveen.easycar_inventory.enums.RoleName;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequireRole {
    RoleName[] value();
}