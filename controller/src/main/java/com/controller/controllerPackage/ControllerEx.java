package com.controller.controllerPackage;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
@ResponseBody
//@RestController
public class ControllerEx {
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to controller package";
    }
}
