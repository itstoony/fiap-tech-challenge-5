package br.com.fiapx.auth.adapter.in.web;

import br.com.fiapx.auth.application.AutenticarUsuarioUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
class LoginController {

    private final AutenticarUsuarioUseCase autenticar;

    LoginController(AutenticarUsuarioUseCase autenticar) {
        this.autenticar = autenticar;
    }

    @PostMapping("/login")
    Map<String, String> login(@Valid @RequestBody LoginRequest request) {
        return Map.of("token", autenticar.executar(request.email(), request.senha()));
    }
}
