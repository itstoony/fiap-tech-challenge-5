package br.com.fiapx.auth.adapter.out;

import br.com.fiapx.auth.application.GeradorToken;
import br.com.fiapx.auth.domain.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Component
class JwtGeradorToken implements GeradorToken {

    private final SecretKey chave;

    JwtGeradorToken(@Value("${jwt.secret}") String segredo) {
        this.chave = Keys.hmacShaKeyFor(segredo.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public String gerar(Usuario usuario) {
        Instant agora = Instant.now();
        return Jwts.builder()
                .subject(usuario.id().toString())
                .claim("email", usuario.email())
                .issuedAt(Date.from(agora))
                .expiration(Date.from(agora.plus(Duration.ofHours(1))))
                .signWith(chave)
                .compact();
    }
}
