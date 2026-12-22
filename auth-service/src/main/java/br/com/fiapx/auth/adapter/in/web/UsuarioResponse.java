package br.com.fiapx.auth.adapter.in.web;

import java.util.UUID;

record UsuarioResponse(UUID id, String nome, String email) {
}
