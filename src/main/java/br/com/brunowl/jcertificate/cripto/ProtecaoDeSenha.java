package br.com.brunowl.jcertificate.cripto;
import java.security.SecureRandom;

public class ProtecaoDeSenha 
{
    private static final int TAMANHO_SALT = 16;

    public static byte[] gerarSalt()
    {
        byte[] salt = new byte[TAMANHO_SALT];
        SecureRandom aleatorio = new SecureRandom();
        aleatorio.nextBytes(salt);
        return salt;
    }
}
