package br.com.brunowl.jcertificate.cripto;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

public class GeradorDeChaves 
{
    private static final String ALGORITMO_PADRAO = "RSA";
    private static final int TAMANHO = 2048;
    public static KeyPair geraPar() throws NoSuchAlgorithmException
    {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance(ALGORITMO_PADRAO);
        keyGen.initialize(TAMANHO);
        KeyPair chave = keyGen.generateKeyPair();
        return chave;
    }


}
