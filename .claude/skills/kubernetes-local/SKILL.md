---
name: kubernetes-local
description: Use SEMPRE que o pedido envolver Kubernetes, Kind, manifest, HPA, Terraform ou deploy local.
---

1. Tudo local com Kind. Nada de AWS.
2. Manifests em `k8s/`, Terraform em `infra/`.
3. Namespace `fiapx`, ConfigMap para configuração, Secret para credenciais.
4. Liveness e readiness em todo serviço.
5. HPA no `processor-service` (CPU 70%), com requests e limits definidos.
6. Imagem Docker multi-stage, runtime só com JRE.
