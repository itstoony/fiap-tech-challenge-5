---
name: arquitetura
description: Use SEMPRE que o pedido for modelar domínio, criar caso de uso, entidade, porta, adaptador ou refatorar camadas.
---

1. Hexagonal: `domain` e `application` sem Spring Web, JPA ou RabbitMQ.
2. DDD: um contexto por serviço, linguagem ubíqua em português.
3. Regras e transições de status ficam no domínio. Transição inválida retorna 422.
4. Status do vídeo: RECEBIDO -> PROCESSANDO -> CONCLUIDO ou ERRO.
5. Banco próprio por serviço, migrações com Flyway.
6. Exceções tratadas num handler global.
