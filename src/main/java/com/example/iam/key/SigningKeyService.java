package com.example.iam.key;

import com.example.iam.domain.SigningKey;
import com.example.iam.repository.SigningKeyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SigningKeyService {

    private final SigningKeyRepository signingKeyRepository;

    /**
     * Lấy key active hiện tại để sign JWT
     */
    public Optional<SigningKey> getActiveKey() {
        return signingKeyRepository.findFirstByActiveTrue();
    }

    /**
     * Lưu key mới vào DB
     */
    public SigningKey saveKey(SigningKey key) {
        return signingKeyRepository.save(key);
    }

    /**
     * Deactivate tất cả key cũ
     */
    public void deactivateAllKeys() {
        signingKeyRepository.findAll().forEach(k -> {
            k.setActive(false);
            signingKeyRepository.save(k);
        });
    }
}
