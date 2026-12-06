package br.com.brunowl.jcertificate.cripto;

import java.nio.file.Path;
import java.security.KeyPair;
import java.util.Arrays;

public class Principal {
	public static void main(String[] args) 
	{
		try {
			System.out.println(Arrays.toString(ProtecaoDeSenha.gerarSalt()));
			System.out.println(Arrays.toString(ProtecaoDeSenha.gerarSalt()));
			/*  
			KeyPair par1 = GeradorDeChaves.geraPar();
			//Arquivo assinado válido - printa true
			Path finn = Path.of("C:\\CODIGOS\\Projetos\\jcertificate-app\\arquivos-teste\\finn.png");
			Path darwin = Path.of("C:\\CODIGOS\\Projetos\\jcertificate-app\\arquivos-teste\\darwin.png");
			byte[] assinatura = Assinador.assinarArquivo(finn, par1.getPrivate());
			System.out.println(Verificador.verificarArquivo(finn, assinatura, par1.getPublic()));

			//Arquivo diferente - printa false
			System.out.println(Verificador.verificarArquivo(darwin, assinatura, par1.getPublic()));
			*/
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
