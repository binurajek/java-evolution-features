package org.binuraj.java25.quantumcrypto;

import java.security.*;
import java.security.spec.NamedParameterSpec;
import javax.crypto.*;

/**
 * JEP 496 - Quantum-Resistant Module-Lattice-Based Key Encapsulation (ML-KEM)
 * JEP 497 - Quantum-Resistant Module-Lattice-Based Digital Signature (ML-DSA)
 * Both FINALIZED in Java 25.
 *
 * These algorithms are NIST-standardized post-quantum cryptography (PQC) algorithms
 * designed to resist attacks from quantum computers.
 *
 * ML-KEM (FIPS 203) - Key Encapsulation Mechanism (replaces RSA/ECDH for key exchange)
 * ML-DSA (FIPS 204) - Digital Signature Algorithm (replaces RSA/ECDSA for signing)
 */
public class QuantumCryptoDemo {

    public static void main(String[] args) throws Exception {
        mlKemDemo();
        mlDsaDemo();
    }

    // ML-KEM: Key Encapsulation Mechanism
    static void mlKemDemo() throws Exception {
        System.out.println("=== ML-KEM (JEP 496) ===");

        // Generate ML-KEM key pair (variants: ML-KEM-512, ML-KEM-768, ML-KEM-1024)
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("ML-KEM");
        kpg.initialize(new NamedParameterSpec("ML-KEM-768"));
        KeyPair keyPair = kpg.generateKeyPair();

        System.out.println("Public key algorithm:  " + keyPair.getPublic().getAlgorithm());
        System.out.println("Private key algorithm: " + keyPair.getPrivate().getAlgorithm());

        // Sender: encapsulate a shared secret using recipient's public key
        KEM senderKem = KEM.getInstance("ML-KEM");
        KEM.Encapsulator encapsulator = senderKem.newEncapsulator(keyPair.getPublic());
        KEM.Encapsulated encapsulated = encapsulator.encapsulate();

        byte[] sharedSecretSender = encapsulated.key().getEncoded();
        byte[] ciphertext         = encapsulated.encapsulation();

        System.out.println("Shared secret (sender) length: " + sharedSecretSender.length + " bytes");
        System.out.println("Ciphertext length: "             + ciphertext.length + " bytes");

        // Receiver: decapsulate using private key to recover the same shared secret
        KEM receiverKem = KEM.getInstance("ML-KEM");
        KEM.Decapsulator decapsulator = receiverKem.newDecapsulator(keyPair.getPrivate());
        byte[] sharedSecretReceiver = decapsulator.decapsulate(ciphertext).getEncoded();

        System.out.println("Secrets match: " + MessageDigest.isEqual(sharedSecretSender, sharedSecretReceiver));
    }

    // ML-DSA: Digital Signature Algorithm
    static void mlDsaDemo() throws Exception {
        System.out.println("\n=== ML-DSA (JEP 497) ===");

        // Generate ML-DSA key pair (variants: ML-DSA-44, ML-DSA-65, ML-DSA-87)
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("ML-DSA");
        kpg.initialize(new NamedParameterSpec("ML-DSA-65"));
        KeyPair keyPair = kpg.generateKeyPair();

        byte[] message = "Quantum-safe signed message".getBytes();

        // Sign the message
        Signature signer = Signature.getInstance("ML-DSA");
        signer.initSign(keyPair.getPrivate());
        signer.update(message);
        byte[] signature = signer.sign();

        System.out.println("Signature length: " + signature.length + " bytes");

        // Verify the signature
        Signature verifier = Signature.getInstance("ML-DSA");
        verifier.initVerify(keyPair.getPublic());
        verifier.update(message);
        boolean valid = verifier.verify(signature);

        System.out.println("Signature valid: " + valid);

        // Tampered message should fail
        byte[] tampered = "Tampered message".getBytes();
        verifier.initVerify(keyPair.getPublic());
        verifier.update(tampered);
        System.out.println("Tampered signature valid: " + verifier.verify(signature));
    }
}
