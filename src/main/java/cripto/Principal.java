package cripto;
import java.nio.charset.StandardCharsets;

public class Principal {
	public static void main(String[] args) 
	{
		try {
			GeradorDeChaves gerador = new GeradorDeChaves();
			//Mensagem assinada válida - printa true
			byte[] mensagem = "Maria Luiza".getBytes(StandardCharsets.UTF_8);
			byte[] mensagemAssinada = Assinador.assinar(mensagem, gerador.geraChave().getPrivate());
			System.out.println(Verificador.verificar(mensagem, mensagemAssinada, gerador.geraChave().getPublic()));

			//Mensagem assinada inválida - mensagem original vai ser alterada após a assinatura
			byte[] mensagemAlterada = "Maria Luiza".getBytes(StandardCharsets.UTF_8); //Maria Luiza -> Maria Luisa, alteração de 1 byte
			System.out.println(Verificador.verificar(mensagemAlterada, mensagemAssinada, gerador.geraChave().getPublic()));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
