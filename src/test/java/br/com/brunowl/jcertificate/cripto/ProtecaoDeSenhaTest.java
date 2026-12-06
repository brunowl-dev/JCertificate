package br.com.brunowl.jcertificate.cripto;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import org.junit.jupiter.api.Test;

public class ProtecaoDeSenhaTest 
{
    @Test
    void senha_correta() throws NoSuchAlgorithmException, InvalidKeySpecException
    {
        byte[] salt = ProtecaoDeSenha.gerarSalt();
		char[] senha = "luiza".toCharArray();
		byte[] hash = ProtecaoDeSenha.gerarHash(senha, salt);
        assertTrue(ProtecaoDeSenha.verificarSenha(senha, salt, hash));
    }

    @Test 
    void senha_incorreta() throws NoSuchAlgorithmException, InvalidKeySpecException
    {
        byte[] salt = ProtecaoDeSenha.gerarSalt();
		char[] senha = "luiza".toCharArray();
        char[] senhaErrada = "luisa".toCharArray();
		byte[] hash = ProtecaoDeSenha.gerarHash(senha, salt);
        assertFalse(ProtecaoDeSenha.verificarSenha(senhaErrada, salt, hash));
    }

    @Test 
    void mesmaSenha_saltsDiferentes() throws NoSuchAlgorithmException, InvalidKeySpecException
    {
        byte[] salt = ProtecaoDeSenha.gerarSalt();
        byte[] saltDiferente = ProtecaoDeSenha.gerarSalt();
		char[] senha = "luiza".toCharArray();
		byte[] hash = ProtecaoDeSenha.gerarHash(senha, salt);
        assertFalse(ProtecaoDeSenha.verificarSenha(senha, saltDiferente, hash));
    }
}
