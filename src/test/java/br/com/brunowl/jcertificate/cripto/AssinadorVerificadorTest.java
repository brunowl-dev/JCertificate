package br.com.brunowl.jcertificate.cripto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import br.com.brunowl.jcertificate.cripto.Assinador;
import br.com.brunowl.jcertificate.cripto.GeradorDeChaves;
import br.com.brunowl.jcertificate.cripto.Verificador;

import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.interfaces.RSAPublicKey;

public class AssinadorVerificadorTest {
    /* Testes por classe:
        Assinador:
            Algoritmo não existente -> lançar exceção NoSuchAlgorithmException
            Chave inválida -> lançar exceção InvalidKeyException
            Chave válida -> assinar com sucesso */
    
    private static KeyPair par1;
    private static KeyPair par2;

    @BeforeAll 
    static void setup() throws NoSuchAlgorithmException {
        par1 = GeradorDeChaves.geraPar();
        par2 = GeradorDeChaves.geraPar();
    }      

    @Test 
    void assinador_chaveInvalida() {
        assertThrows(InvalidKeyException.class, () -> {
            Assinador.assinar("Mensagem".getBytes(StandardCharsets.UTF_8), null);
        });
    }

    @Test 
    void assinador_chaveValida() throws Exception {
        //Isso não é um teste de assinatura, mas sim de que a assinatura foi gerada com sucesso. A verificação da assinatura é feita em outro teste.
        byte[] assinatura = Assinador.assinar("Mensagem".getBytes(StandardCharsets.UTF_8), par1.getPrivate());
        assertEquals(256, assinatura.length);
    }

    /* Verificador:
            Chave inválida -> lançar exceção InvalidKeyException
            Algoritmo não existente -> lançar exceção NoSuchAlgorithmException
            Assinatura válida -> retorna sucesso
            Assinatura inválida -> retorna falso */

    @Test 
    void verificador_chaveInvalida() {
        assertThrows(InvalidKeyException.class, () -> {
            Verificador.verificar("Mensagem".getBytes(StandardCharsets.UTF_8), "Assinatura".getBytes(StandardCharsets.UTF_8), null);
        });
    }

    @Test
    void verificador_assinaturaValida() throws Exception {
        byte[] mensagem = "Mensagem".getBytes(StandardCharsets.UTF_8);
        byte[] mensagemAssinada = Assinador.assinar(mensagem, par1.getPrivate());
        assertTrue(Verificador.verificar(mensagem, mensagemAssinada, par1.getPublic()));
    }

    @Test 
    void verificador_assinaturaInvalida() throws Exception {
        byte[] mensagem = "Mensagem".getBytes(StandardCharsets.UTF_8);
        byte[] assinatura = Assinador.assinar(mensagem, par1.getPrivate());
        byte[] mensagemAlterada = "mensagem".getBytes(StandardCharsets.UTF_8);
        assertEquals(false, Verificador.verificar(mensagemAlterada, assinatura, par1.getPublic()));
    }

    @Test
    void verificador_assinaturaComOutraChave() throws Exception {
        byte[] mensagem = "Mensagem".getBytes(StandardCharsets.UTF_8);
        byte[] assinatura = Assinador.assinar(mensagem, par1.getPrivate());
        assertEquals(false, Verificador.verificar(mensagem, assinatura, par2.getPublic()));
    }

    @Test
    void verificador_assinaturaComTamanhoErrado() throws Exception {
        byte[] mensagem = "Mensagem".getBytes(StandardCharsets.UTF_8);
        byte[] assinatura = new byte[10];
        assertThrows(SignatureException.class, () -> {
            Verificador.verificar(mensagem, assinatura, par1.getPublic());
        });
    }

    @Test
    void verificador_assinaturaComConteudoLixo() throws Exception {
        byte[] mensagem = "Mensagem".getBytes(StandardCharsets.UTF_8);
        byte[] assinatura = new byte[256];
        assertEquals(false, Verificador.verificar(mensagem, assinatura, par1.getPublic()));
    }

    @Test 
    void verifica_tamanhoChave() throws Exception 
    {
        KeyPair chaveTeste = GeradorDeChaves.geraPar();
        RSAPublicKey publica = (RSAPublicKey) chaveTeste.getPublic();
        assertEquals(2048, publica.getModulus().bitLength());
    }
}
