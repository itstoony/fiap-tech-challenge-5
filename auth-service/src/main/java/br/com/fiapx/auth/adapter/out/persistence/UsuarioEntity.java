package br.com.fiapx.auth.adapter.out.persistence;

import br.com.fiapx.auth.domain.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "usuarios")
class UsuarioEntity {

    @Id
    private UUID id;

    private String nome;

    private String email;

    @Column(name = "senha_hash")
    private String senhaHash;

    protected UsuarioEntity() {
    }

    UsuarioEntity(UUID id, String nome, String email, String senhaHash) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
    }

    Usuario paraDominio() {
        return new Usuario(id, nome, email, senhaHash);
    }
}
