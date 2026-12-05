package br.com.brunowl.jcertificate.cripto;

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
}
