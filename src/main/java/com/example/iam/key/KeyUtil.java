package com.example.iam.key;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.*;
import java.util.Base64;

public class KeyUtil {

    /**
     * Convert PrivateKey -> PEM string (PKCS#8)
     */
    public static String toPemPrivateKey(PrivateKey privateKey) {
        String base64 = Base64.getEncoder().encodeToString(privateKey.getEncoded());
        return wrapPem(base64, "PRIVATE KEY");
    }

    /**
     * Convert PublicKey -> PEM string (X.509)
     */
    public static String toPemPublicKey(PublicKey publicKey) {
        String base64 = Base64.getEncoder().encodeToString(publicKey.getEncoded());
        return wrapPem(base64, "PUBLIC KEY");
    }

    /**
     * Convert PEM string -> PrivateKey
     */
    public static PrivateKey fromPemPrivateKey(String pem) throws Exception {
        String base64 = pem
                .replaceAll("-----BEGIN PRIVATE KEY-----", "")
                .replaceAll("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");
        byte[] decoded = Base64.getDecoder().decode(base64);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        return kf.generatePrivate(spec);
    }

    /**
     * Convert PEM string -> PublicKey
     */
    public static PublicKey fromPemPublicKey(String pem) throws Exception {
        String base64 = pem
                .replaceAll("-----BEGIN PUBLIC KEY-----", "")
                .replaceAll("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");
        byte[] decoded = Base64.getDecoder().decode(base64);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        return kf.generatePublic(spec);
    }

    /**
     * Wrap Base64 string thành PEM format
     */
    private static String wrapPem(String base64, String type) {
        StringBuilder sb = new StringBuilder();
        sb.append("-----BEGIN ").append(type).append("-----\n");
        int index = 0;
        while (index < base64.length()) {
            int end = Math.min(index + 64, base64.length());
            sb.append(base64, index, end).append("\n");
            index = end;
        }
        sb.append("-----END ").append(type).append("-----\n");
        return sb.toString();
    }
}
