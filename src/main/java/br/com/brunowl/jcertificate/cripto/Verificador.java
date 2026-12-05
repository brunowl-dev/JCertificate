package br.com.brunowl.jcertificate.cripto;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;

public class Verificador 
{
    private static final String ALGORITMO_PADRAO = "SHA256withRSA";
    public static boolean verificar(byte[] mensagem, byte[] mensagemAssinada, PublicKey chave) throws InvalidKeyException, NoSuchAlgorithmException, SignatureException
    {
        Signature verificador = Signature.getInstance(ALGORITMO_PADRAO);
        verificador.initVerify(chave);
        verificador.update(mensagem);
        return verificador.verify(mensagemAssinada);
    }

    public static boolean verificarArquivo(Path arquivo, byte[] assinatura, PublicKey chave) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, IOException
    {
        Signature verificador = Signature.getInstance(ALGORITMO_PADRAO);
        verificador.initVerify(chave);

        byte[] buffer = new byte[8192];
        try (InputStream entrada = Files.newInputStream(arquivo))
        {
            int lidos;
            while ((lidos = entrada.read(buffer)) != -1)
            {
                verificador.update(buffer, 0, lidos);
            }
            return verificador.verify(assinatura);
        }
    }
}
