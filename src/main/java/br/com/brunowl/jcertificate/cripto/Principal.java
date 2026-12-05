package br.com.brunowl.jcertificate.cripto;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;

public class Principal {
	public static void main(String[] args) 
	{
		try {
			KeyPair par1 = GeradorDeChaves.geraPar();
			//Mensagem assinada válida - printa true
			byte[] mensagem = "Maria Luiza".getBytes(StandardCharsets.UTF_8);
			byte[] mensagemAssinada = Assinador.assinar(mensagem, par1.getPrivate());
			System.out.println(Verificador.verificar(mensagem, mensagemAssinada, par1.getPublic()));

			//Mensagem assinada inválida - mensagem original vai ser alterada após a assinatura
			byte[] mensagemAlterada = "Maria Luisa".getBytes(StandardCharsets.UTF_8); //Maria Luiza -> Maria Luisa, alteração de 1 byte
			System.out.println(Verificador.verificar(mensagemAlterada, mensagemAssinada, par1.getPublic()));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
