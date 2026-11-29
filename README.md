# ACMEPolling (Trabalho II, POO 2026/2)

Spring Boot + Vaadin (Maven).

## Como rodar
Requisito: JDK 21 ou superior e internet na primeira vez (baixa dependências e monta o frontend, pode levar alguns minutos).

    ./mvnw spring-boot:run          (Linux/Mac)
    mvnw.cmd spring-boot:run        (Windows)

Abre em http://localhost:8080

## Estrutura
- `src/main/java/Main.java`: ponto de entrada
- `src/main/java/aplicacao/`: Spring, telas Vaadin (@Route), AppACMEPolling (inicializar)
- `src/main/java/dados/`: modelo e catálogos (sem Spring). BaseDados é criada em `aplicacao/Configuracao` e injetada por construtor.

## Regras do grupo
- Uma branch por pessoa, só editar os próprios arquivos.
- Não commitar target/, bin/, node_modules/.
- Só dar merge na main se compilar.
