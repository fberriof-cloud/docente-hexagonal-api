package com.proyecto.docente_hexagonal.infrastructure.adapters.in;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String welcome() {
        return "welcome";  // Carga welcome.html desde /templates/
    }
}
