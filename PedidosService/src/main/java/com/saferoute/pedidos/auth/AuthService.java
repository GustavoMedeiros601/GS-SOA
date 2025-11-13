package com.saferoute.pedidos.auth;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    // usuário fixo para simplificar a GS
    private static final String USER_EMAIL = "admin@saferoute.com";
    private static final String USER_SENHA = "123456";

    public AuthResponse login(AuthRequest request) {
        if (USER_EMAIL.equals(request.getEmail()) &&
                USER_SENHA.equals(request.getSenha())) {

            String token = JwtUtil.generateToken(request.getEmail());
            return new AuthResponse(token);
        }

        // aqui é simples e direto: credencial errada
        throw new RuntimeException("Credenciais inválidas");
    }
}
