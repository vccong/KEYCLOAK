package com.example.iam.key;

import com.example.iam.domain.SigningKey;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.time.Instant;

@Component
@RequiredArgsConstructor
public class KeyRotationScheduler {

    private final SigningKeyService signingKeyService;

    /**
     * Tự động rotate key mỗi ngày lúc 00:00
     */
    @Scheduled(cron = "0 0 0 * * *")
    public void rotateKeyDaily() throws Exception {
        // deactivate old keys
        signingKeyService.deactivateAllKeys();

        // sinh key mới
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair keyPair = keyGen.generateKeyPair();

        SigningKey newKey = SigningKey.builder()
                .keyId("key-" + Instant.now().toEpochMilli())
                .privateKeyPem(KeyUtil.toPemPrivateKey(keyPair.getPrivate()))
                .publicKeyPem(KeyUtil.toPemPublicKey(keyPair.getPublic()))
                .active(true)
                .build();

        signingKeyService.saveKey(newKey);
        System.out.println("Rotated signing key: " + newKey.getKeyId());
    }
}
