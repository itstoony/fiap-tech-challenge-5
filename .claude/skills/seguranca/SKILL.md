---
name: seguranca
description: Use SEMPRE que o pedido envolver login, senha, JWT, autorização, endpoint protegido ou upload de arquivo.
---

1. Spring Security stateless com JWT. Senha com BCrypt.
2. Cada usuário só acessa os próprios vídeos.
3. Valide tipo e tamanho do upload. Nunca use o nome enviado como caminho.
4. Segredos por variável de ambiente.
5. Restrinja o Swagger fora do ambiente de desenvolvimento.
6. Quando pedido, rode o OWASP Dependency-Check.
