package com.mery.utils;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utilidad para generar hashes MD5 de contraseñas.
 */
public class PasswordUtils {

    /**
     * Genera el hash MD5 de una cadena de texto.
     * 
     * @param texto La cadena a hashear (ej: contraseña en texto plano)
     * @return Hash MD5 en formato hexadecimal de 32 caracteres
     */
    public static String getMD5(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(texto.getBytes());
            BigInteger number = new BigInteger(1, messageDigest);
            String hashText = number.toString(16);
            // Rellenar con ceros a la izquierda si es necesario
            while (hashText.length() < 32) {
                hashText = "0" + hashText;
            }
            return hashText;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al generar MD5", e);
        }
    }
}