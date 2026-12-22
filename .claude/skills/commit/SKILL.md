---
name: commit
description: Use SEMPRE que o pedido for commitar, fazer commit, criar branch ou começar a implementar uma feature.
---

## Branch
1. Nunca faça commit direto na `main`.
2. Crie a branch antes de implementar: `feature/nome-curto`, `fix/nome-curto` ou `docs/nome-curto`.

## Commit
1. Confira `git status` e `git diff`. Não inclua `.env` nem segredos.
2. Conventional Commits: `tipo(escopo): descrição`.
3. Tipos: `feat`, `fix`, `docs`, `test`, `refactor`, `chore`, `ci`.
4. Um assunto por commit.
5. Nunca adicione `Co-Authored-By` nem qualquer menção ao Claude ou a IA.
6. Não faça push sem pedido explícito.
