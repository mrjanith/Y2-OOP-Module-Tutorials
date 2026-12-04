package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/info")
    public String getInfo(){
        return "A Maven-based Spring Boot application structured with standard controllers (HelloController, InfoController) and a data model class (Person).";
    }

}
