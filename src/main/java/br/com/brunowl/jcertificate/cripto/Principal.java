package br.com.brunowl.jcertificate.cripto;

import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyStore.ProtectionParameter;
import java.util.Arrays;

public class Principal {
	public static void main(String[] args) 
	{
		try {
			byte[] salt = ProtecaoDeSenha.gerarSalt();
			char[] senha = "luiza".toCharArray();
			byte[] hash = ProtecaoDeSenha.gerarHash(senha, salt);
			System.out.println(ProtecaoDeSenha.verificarSenha(senha, salt, hash));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
