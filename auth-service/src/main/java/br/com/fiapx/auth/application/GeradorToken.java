package br.com.fiapx.auth.application;

import br.com.fiapx.auth.domain.Usuario;

public interface GeradorToken {
    String gerar(Usuario usuario);
}
