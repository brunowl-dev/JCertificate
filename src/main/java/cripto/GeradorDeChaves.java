package cripto;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

public class GeradorDeChaves 
{
    private static final String ALGORITMO_PADRAO = "RSA";
    private static final int TAMANHO = 2048;
    public static KeyPair geraPar() throws NoSuchAlgorithmException
    {
        KeyPairGenerator keyGen;
	    KeyPair chave;
        keyGen = KeyPairGenerator.getInstance(ALGORITMO_PADRAO);
        keyGen.initialize(TAMANHO);
        chave = keyGen.generateKeyPair();
        return chave;
    }


}
