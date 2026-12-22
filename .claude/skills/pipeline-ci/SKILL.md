---
name: pipeline-ci
description: Use SEMPRE que o pedido for criar ou alterar CI, CD, pipeline ou GitHub Actions.
---

1. Workflow em `.github/workflows/`.
2. Em pull request: build e testes com Java 21 e cache do Maven.
3. Na main: build das imagens Docker.
4. Segredos apenas via GitHub Secrets.
5. Não faça deploy nem push sem pedido explícito.
6. Use `mvn clean verify`, falhando se a cobertura ficar abaixo de 80%.
7. `main` protegida: pull request e checks obrigatórios.
