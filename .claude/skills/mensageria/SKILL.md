---
name: mensageria
description: Use SEMPRE que o pedido envolver fila, RabbitMQ, evento, publicação ou consumo de mensagem.
---

1. Fila durável e mensagem persistente, com confirmação de publicação.
2. Ack só depois de processar e salvar o resultado.
3. Retry limitado com espera; depois, DLQ.
4. Consumidor idempotente: a mesma mensagem não processa duas vezes.
5. Ao falhar de vez, marque o vídeo como ERRO e publique a notificação.
6. Teste sucesso, retry e DLQ.
7. Topic exchange `fiapx.events`, com eventos como `video.recebido`, `video.processado` e `video.falhou`.
8. Saga coreografada, com compensação por evento.
9. Para não perder requisição: grave o vídeo e o evento (outbox) na mesma transação e publique depois do commit.
