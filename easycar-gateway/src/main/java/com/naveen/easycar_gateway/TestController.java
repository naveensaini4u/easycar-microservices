package com.naveen.easycar_gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/gateway-test")
    public String test() {
        return "Gateway is running";
    }
}
