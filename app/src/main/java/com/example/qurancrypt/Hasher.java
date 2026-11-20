package com.example.qurancrypt;

import java.security.MessageDigest;

public class Hasher {
    public static String hash(String binary) throws Exception {
        //MessageDigest is javas built in cryptographic hashing class
        //create SHA-512 hashing object
        MessageDigest md = MessageDigest.getInstance("SHA-512");

        //convert binary string into bytes then hash it
        //digest() performs the actual hashing process
        byte[] hashBytes = md.digest(binary.getBytes());

        StringBuilder hex = new StringBuilder(); //to build/store final hexadecimal hash
        for (byte b : hashBytes) { //loop through each hashed byte
            hex.append(String.format("%02x", b)); //convert each byte into 2-digit hexadecimal format + append/add it into final hash string
        }
        return hex.toString(); //return final hash as hexadecimal string
    }
}