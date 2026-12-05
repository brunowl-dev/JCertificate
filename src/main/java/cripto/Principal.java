package cripto;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;

public class Principal {
	public static void main(String[] args) 
	{
		try {
			KeyPair chave1 = GeradorDeChaves.geraPar();
			KeyPair chave2 = GeradorDeChaves.geraPar();
			//Mensagem assinada válida - printa true
			byte[] mensagem = "Maria Luiza".getBytes(StandardCharsets.UTF_8);
			byte[] mensagemAssinada = Assinador.assinar(mensagem, chave1.getPrivate());
			System.out.println(Verificador.verificar(mensagem, mensagemAssinada, chave1.getPublic()));

			//Mensagem assinada inválida - mensagem original vai ser alterada após a assinatura
			byte[] mensagemAlterada = "Maria Luisa".getBytes(StandardCharsets.UTF_8); //Maria Luiza -> Maria Luisa, alteração de 1 byte
			System.out.println(Verificador.verificar(mensagemAlterada, mensagemAssinada, chave2.getPublic()));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
