---
name: rodar-testes
description: Use ao rodar testes ou verificar se uma mudança quebrou algo.
---

1. Rode `mvn -q test`.
2. Se não existir nenhum teste, avise. Não diga que passou.
3. Se passar, responda em uma linha com o total de testes.
4. Se falhar, mostre uma tabela: teste, causa provável, arquivo.
5. Não altere código sem pedir.

## Padrão dos testes
- JUnit 5 e Mockito para unidade, MockMvc para controllers.
- Cucumber para o fluxo principal: enviar, processar e baixar.
- JaCoCo com mínimo de 80% no domínio e nos casos de uso.
