package com.example.iam.key;

import com.example.iam.domain.SigningKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.PrivateKey;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final SigningKeyService signingKeyService;

    /**
     * Tạo JWT
     *
     * @param subject subject token (userId)
     * @param claims  các thông tin kèm theo
     * @param ttlSeconds thời gian sống token
     * @return JWT string
     */
    public String generateToken(String subject, Map<String, Object> claims, long ttlSeconds) throws Exception {
        var keyOpt = signingKeyService.getActiveKey();
        if (keyOpt.isEmpty()) throw new RuntimeException("No active signing key");

        SigningKey key = keyOpt.get();
        PrivateKey privateKey = KeyUtil.fromPemPrivateKey(key.getPrivateKeyPem());

        Instant now = Instant.now();
        return Jwts.builder()
                .setHeaderParam("kid", key.getKeyId())
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
                .signWith(privateKey, SignatureAlgorithm.RS256)
                .compact();
    }
}
