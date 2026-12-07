# temperatura-ci

Projeto da Terceira Atividade Prática de GC-ES 26/2: Jenkins com Docker.

Conversão de temperatura (F para C e C para F) em Java 17 com Maven e JUnit 5. O pipeline do Jenkins roda em duas etapas isoladas, cada uma em seu próprio container:

| Etapa | Arquivo | Comando no container |
|---|---|---|
| Build | `docker-compose.build.yml` | `mvn clean test-compile` |
| Testes | `docker-compose.test.yml` | `mvn surefire:test` |

## Como usar

1. Jenkins e Docker instalados na máquina, com o usuário do Jenkins no grupo docker.
2. Criar um job do tipo Pipeline, com Definition "Pipeline script from SCM", SCM Git apontando para este repositório e Script Path "Jenkinsfile".
3. Cenário 1 (tudo certo): Build with Parameters sem marcar FORCAR_ERRO_COMPILACAO.
4. Cenário 2 (deu ruim): Build with Parameters marcando FORCAR_ERRO_COMPILACAO, o que injeta um arquivo Java com erro de sintaxe e faz a etapa de build falhar.
