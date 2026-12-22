package br.com.fiapx.auth.adapter.in.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

record CadastroRequest(
        @NotBlank @Size(max = 100) String nome,
        @NotBlank @Email @Size(max = 150) String email,
        // BCrypt aceita no máximo 72 bytes
        @NotBlank @Size(min = 8, max = 72) String senha) {
}
