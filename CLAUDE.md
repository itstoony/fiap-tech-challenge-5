# FIAP X

## O que é
Tech Challenge da Fase 5 (Hackathon) da pós em Software Architecture da FIAP. O usuário envia um vídeo e baixa um `.zip` com as imagens (frames). Requisitos completos em `docs/desafio.md`.

A FIAP forneceu um projeto base por link de download. Ele ainda não está neste repositório: peça ao usuário antes de implementar a extração de frames.

## Decisões
- Java 21, Spring Boot 3.5.3, Maven (multi-módulo).
- Tudo local, sem AWS: Docker Compose primeiro, Kind depois.
- PostgreSQL (um banco por serviço), RabbitMQ, Redis (cache de status).
- Um agente só, sem multi-agentes.

## Serviços
| Serviço | Porta | Responsabilidade |
|---|---|---|
| `auth-service` | 8081 | Cadastro, login, emissão de JWT |
| `video-service` | 8082 | Upload, status, download |
| `processor-service` | 8083 | Consome a fila, extrai frames, gera o zip |

## Endpoints
| Método | Rota | Serviço | Status |
|---|---|---|---|
| POST | `/api/auth/cadastro` | auth | feito |
| POST | `/api/auth/login` | auth | feito, falta rodar o build |
| POST | `/api/videos` (multipart) | video | a fazer, retorna 202 |
| GET | `/api/videos` | video | a fazer, lista só os do usuário |
| GET | `/api/videos/{id}` | video | a fazer |
| GET | `/api/videos/{id}/download` | video | a fazer, só se CONCLUIDO |

O `processor-service` não tem endpoint de negócio, só Actuator.

## Contratos
- JWT HS256, `sub` = id do usuário, expira em 1 hora. Segredo em `JWT_SECRET`, o mesmo nos serviços que validam.
- Status: RECEBIDO -> PROCESSANDO -> CONCLUIDO ou ERRO.
- Exchange `fiapx.events`: `video.recebido` (video -> processor), `video.processado` e `video.falhou` (processor -> video).
- Arquivos em volume compartilhado entre `video-service` e `processor-service`. A mensagem leva o id e o caminho, nunca o arquivo.

## Passo a passo
1. [ ] `git init` e primeiro commit. Daqui em diante, uma branch por feature.
2. [ ] `mvn clean install` e correção do que quebrar no `auth-service`.
3. [ ] Subir `auth-service` no Compose e testar cadastro e login com curl.
4. [ ] JaCoCo com mínimo de 80% em domínio e casos de uso.
5. [ ] `video-service`: validar o JWT, upload, listagem e consulta.
6. [ ] Mensageria: RabbitMQ, outbox, retry e DLQ.
7. [ ] `processor-service`: extrair frames, gerar zip, publicar resultado. Processar vários em paralelo.
8. [ ] Download do zip.
9. [ ] Notificação de erro por e-mail (MailHog local).
10. [ ] Redis no status.
11. [ ] Prometheus e Grafana.
12. [ ] GitHub Actions.
13. [ ] Manifests Kubernetes com Kind e HPA.
14. [ ] Cucumber no fluxo enviar, processar e baixar.
15. [ ] Documentação e roteiro do vídeo.

## Entregáveis
Documentação da arquitetura, script do banco (migrações Flyway), link do GitHub e vídeo de até 10 minutos.

## Como rodar
```bash
cp .env.example .env   # ajuste senhas e JWT_SECRET (32+ caracteres)
mvn clean install
docker compose up --build
```

## Skills
Em `.claude/skills`: `arquitetura`, `criar-microsservico`, `seguranca`, `mensageria`, `rodar-testes`, `commit`, `pipeline-ci`, `kubernetes-local`, `observabilidade`, `documentacao`.

## Regras
- Faça um passo por vez, só quando pedido. Ao terminar, marque o passo aqui.
- Arquitetura hexagonal em cada serviço, seguindo o padrão do `auth-service`.
- Não diga que funciona sem ter rodado os testes.
