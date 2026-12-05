package cripto;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

public class GeradorDeChaves 
{
    public KeyPair geraChave()
    {
        KeyPairGenerator keyGen;
	    KeyPair chave;
        try {
            keyGen = KeyPairGenerator.getInstance("RSA");
            keyGen.initialize(2048);
            chave = keyGen.generateKeyPair();
            return chave;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
		return null;
    }


}
