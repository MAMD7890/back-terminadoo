package com.example.back.Dtos;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Converter
public class AttributeEncryptor implements AttributeConverter<String, String> {

    private static final String ALGORITHM = "AES/ECB/PKCS5Padding";
    private static final String SECRET_KEY = "12345678901234567890123456789012"; // 32 bytes

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null || attribute.isEmpty()) return attribute;
        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec key = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8), "AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);

            byte[] encryptedBytes = cipher.doFinal(attribute.getBytes(StandardCharsets.UTF_8));

            // Convertir bytes a números decimales concatenados
            StringBuilder numeric = new StringBuilder();
            for (byte b : encryptedBytes) {
                numeric.append(String.format("%03d", b & 0xFF)); // siempre 3 dígitos por byte
            }
            return numeric.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error al encriptar el valor", e);
        }
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) return dbData;
        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec key = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8), "AES");
            cipher.init(Cipher.DECRYPT_MODE, key);

            // Convertir la cadena de números en bytes de 3 dígitos cada uno
            int len = dbData.length();
            byte[] encryptedBytes = new byte[len / 3];
            for (int i = 0; i < len; i += 3) {
                encryptedBytes[i / 3] = (byte) Integer.parseInt(dbData.substring(i, i + 3));
            }

            byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
            return new String(decryptedBytes, StandardCharsets.UTF_8);

        } catch (Exception e) {
            return dbData; // evita que falle con datos viejos
        }
    }
}
