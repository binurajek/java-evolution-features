package org.binuraj.java8.base64;

import java.util.Base64;
import java.nio.charset.StandardCharsets;

/**
 * Java 8 - Base64 Encoding/Decoding
 * Built-in Base64 support: Basic, URL-safe, and MIME variants.
 */
public class Base64Demo {

    public static void main(String[] args) {
        String original = "Hello, Java 8 Base64! Special chars: +/=";

        // 1. Basic encoder/decoder
        String encoded = Base64.getEncoder().encodeToString(original.getBytes(StandardCharsets.UTF_8));
        String decoded = new String(Base64.getDecoder().decode(encoded), StandardCharsets.UTF_8);
        System.out.println("Original: " + original);
        System.out.println("Encoded:  " + encoded);
        System.out.println("Decoded:  " + decoded);

        // 2. URL-safe encoder (replaces + with - and / with _)
        String urlEncoded = Base64.getUrlEncoder().encodeToString(original.getBytes(StandardCharsets.UTF_8));
        String urlDecoded = new String(Base64.getUrlDecoder().decode(urlEncoded), StandardCharsets.UTF_8);
        System.out.println("URL Encoded: " + urlEncoded);
        System.out.println("URL Decoded: " + urlDecoded);

        // 3. Without padding
        String noPad = Base64.getEncoder().withoutPadding().encodeToString("test".getBytes());
        System.out.println("No padding: " + noPad);

        // 4. MIME encoder (76-char lines with CRLF)
        byte[] largeData = "This is a longer string that will be wrapped in MIME base64 encoding format".getBytes();
        String mimeEncoded = Base64.getMimeEncoder().encodeToString(largeData);
        System.out.println("MIME Encoded:\n" + mimeEncoded);

        // 5. Encode/decode byte arrays directly
        byte[] bytes   = {72, 101, 108, 108, 111};
        byte[] enc     = Base64.getEncoder().encode(bytes);
        byte[] dec     = Base64.getDecoder().decode(enc);
        System.out.println("Byte decode: " + new String(dec));
    }
}
