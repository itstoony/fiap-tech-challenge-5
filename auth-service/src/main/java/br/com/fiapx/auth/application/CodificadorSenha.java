package br.com.fiapx.auth.application;

public interface CodificadorSenha {
    String codificar(String senha);

    boolean confere(String senha, String hash);
}
