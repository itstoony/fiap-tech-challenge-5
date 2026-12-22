---
name: observabilidade
description: Use SEMPRE que o pedido envolver logs, métricas, monitoramento, Prometheus, Grafana ou alertas.
---

1. Actuator e Micrometer expondo métricas para o Prometheus.
2. Logs em JSON com o id do vídeo. Sem senha ou token.
3. Métricas de negócio: vídeos recebidos, concluídos, com erro e tempo de processamento.
4. Dashboard do Grafana versionado no repositório.
5. Alertas para taxa de erro, fila crescendo e serviço fora.
