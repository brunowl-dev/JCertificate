package br.com.brunowl.jcertificate.cripto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;

public class Assinador {
    private static final String ALGORITMO_PADRAO = "SHA256withRSA";

    public static byte[] assinar(byte[] mensagem, PrivateKey chave) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException
    {
        Signature assinador = Signature.getInstance(ALGORITMO_PADRAO);
        assinador.initSign(chave);
        assinador.update(mensagem);
        return assinador.sign();
    }

    public static byte[] assinarArquivo(Path arquivo, PrivateKey chave) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, IOException
    {
        Signature assinador = Signature.getInstance(ALGORITMO_PADRAO);
        assinador.initSign(chave);
        byte[] buffer = new byte[8192];

        try (InputStream entrada = Files.newInputStream(arquivo)) 
        {
            int lidos;
            while ((lidos = entrada.read(buffer)) != -1) 
            {
                    assinador.update(buffer, 0, lidos);
            }
            return assinador.sign();
        }
    }
}
