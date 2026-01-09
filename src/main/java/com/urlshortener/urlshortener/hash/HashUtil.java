package com.urlshortener.urlshortener.hash;

import java.security.MessageDigest;

public class HashUtil {
    public static String sha256(String base, int length) {
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(base.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if(hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString().substring(0, length);
        } catch(Exception ex){
           throw new RuntimeException(ex);
        }
    }
}
