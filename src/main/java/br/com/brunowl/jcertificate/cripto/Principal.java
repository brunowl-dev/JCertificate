package br.com.brunowl.jcertificate.cripto;

import java.nio.file.Path;
import java.security.KeyPair;

public class Principal {
	public static void main(String[] args) 
	{
		try {
			/*gere um par com GeradorDeChaves.geraPar();
crie o Path com Path.of("caminho/do/arquivo.txt");
chame Assinador.assinarArquivo(caminho, par.getPrivate()) e guarde o byte[] que ele devolve;
passe esse byte[] para Verificador.verificarArquivo(caminho, assinatura, par.getPublic()). Deve imprimir true;
edite 1 caractere do arquivo, rode só a verificação de novo e confira que dá false.* */
			KeyPair par1 = GeradorDeChaves.geraPar();
			//Arquivo assinado válido - printa true
			Path finn = Path.of("C:\\CODIGOS\\Projetos\\jcertificate-app\\arquivos-teste\\finn.png");
			Path darwin = Path.of("C:\\CODIGOS\\Projetos\\jcertificate-app\\arquivos-teste\\darwin.png");
			byte[] assinatura = Assinador.assinarArquivo(finn, par1.getPrivate());
			System.out.println(Verificador.verificarArquivo(finn, assinatura, par1.getPublic()));

			//Arquivo diferente - printa false
			System.out.println(Verificador.verificarArquivo(darwin, assinatura, par1.getPublic()));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
