package br.com.brunowl.jcertificate.cripto;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class ProtecaoDeSenha 
{
    private static final int TAMANHO_SALT = 16;
    private static final String ALGORITMO_PADRAO = "PBKDF2WithHmacSHA256";
    private static final int ITERACOES = 600000;
    private static final int TAMANHO_HASH_BITS = 256;

    public static byte[] gerarSalt()
    {
        byte[] salt = new byte[TAMANHO_SALT];
        SecureRandom aleatorio = new SecureRandom();
        aleatorio.nextBytes(salt);
        return salt;
    }

    public static byte[] gerarHash(char[] senha, byte[] salt) throws NoSuchAlgorithmException, InvalidKeySpecException
    {
        PBEKeySpec spec = new PBEKeySpec(senha, salt, ITERACOES, TAMANHO_HASH_BITS);
        SecretKeyFactory fabrica = SecretKeyFactory.getInstance(ALGORITMO_PADRAO);
        SecretKey chave = fabrica.generateSecret(spec);
        return chave.getEncoded();
    }

    public static boolean verificarSenha(char[] senha, byte[] salt, byte[] hashEsperado) throws NoSuchAlgorithmException, InvalidKeySpecException
    {
        byte[] hashCalculado = gerarHash(senha, salt);
        return MessageDigest.isEqual(hashEsperado, hashCalculado);
    }
}
