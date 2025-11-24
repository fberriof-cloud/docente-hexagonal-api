package com.proyecto.docente_hexagonal.infrastructure.adapters.in;

import com.proyecto.docente_hexagonal.application.services.CrearUsuarioService;
import com.proyecto.docente_hexagonal.application.services.LoginService;
import com.proyecto.docente_hexagonal.application.services.RecordarPasswordService;
import com.proyecto.docente_hexagonal.domain.model.aggregates.Usuario;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioRestController {

    private final CrearUsuarioService crearUsuarioService;
    private final LoginService loginService;
    private final RecordarPasswordService recordarPasswordService;

    public UsuarioRestController(
            CrearUsuarioService crearUsuarioService,
            LoginService loginService,
            RecordarPasswordService recordarPasswordService
    ) {
        this.crearUsuarioService = crearUsuarioService;
        this.loginService = loginService;
        this.recordarPasswordService = recordarPasswordService;
    }

    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return crearUsuarioService.crearUsuario(usuario);
    }

    @PostMapping("/login")
public String login(@RequestParam("usuario") String username,
                    @RequestParam("password") String password) {

    boolean resultado = loginService.login(username, password);
    return resultado ? "Login correcto" : "Credenciales incorrectas";
}


    @PostMapping("/recordar-password")
    public String recordarPassword(@RequestParam String email) {
        return recordarPasswordService.recordarPassword(email);
    }
}
