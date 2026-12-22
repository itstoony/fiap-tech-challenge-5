package br.com.fiapx.auth.adapter.in.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

record LoginRequest(@NotBlank String email, @NotBlank @Size(max = 72) String senha) {
}
