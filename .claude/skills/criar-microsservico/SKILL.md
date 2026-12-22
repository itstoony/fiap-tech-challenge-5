---
name: criar-microsservico
description: Use SEMPRE que o pedido for criar um serviço ou microsserviço neste projeto.
---

1. Leia `docs/desafio.md` e confirme a responsabilidade do serviço.
2. Crie o módulo Maven com as camadas `domain`, `application`, `adapter/in`, `adapter/out`.
3. `domain` sem dependência do Spring.
4. Adicione Dockerfile, healthcheck (Actuator) e a entrada no `docker-compose.yml`.
5. Segredos só por variável de ambiente.
6. Termine rodando os testes e listando os arquivos criados.
