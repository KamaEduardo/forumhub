package com.forumhub.forumhub.controller;

import com.forumhub.forumhub.security.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final TokenService tokenService;

    public AuthController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDTO dados){

        return tokenService.gerarToken(dados.login());
    }

}

record LoginDTO(String login, String senha){}