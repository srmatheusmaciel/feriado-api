
# API de Verificação de Feriados Nacionais

Este projeto é um microsserviço Spring Boot desenvolvido como parte do curso de "Desenvolvimento Avançado com Spring e Microsserviços". A sua única responsabilidade é atuar como um intermediário inteligente, consumindo uma API externa de feriados nacionais e fornecendo um endpoint simples e consolidado para outras aplicações.

## Funcionalidade Principal

O objetivo desta API é abstrair a complexidade de consultar dados de feriados de uma fonte externa. Ela consome a [BrasilAPI](https://brasilapi.com.br/) para obter a lista de feriados de um determinado ano e, em seguida, expõe um endpoint que permite verificar se uma data específica é um feriado nacional.

Este serviço foi criado para ser consumido pelo projeto `matheusmacielapi`, enriquecendo a sua lógica de negócio de agendamentos.

## Tecnologias Utilizadas

  * **Java 21**
  * **Spring Boot**
  * **Spring Web**: Para a criação do endpoint REST.
  * **Spring Cloud OpenFeign**: Para o consumo declarativo e elegante da BrasilAPI.
  * **Lombok**: Para reduzir o código boilerplate em DTOs.
  * **Maven**: Como gestor de dependências e build.

## Como Executar o Projeto

**Pré-requisitos:**

  * JDK 21 ou superior
  * Apache Maven 3.8 ou superior

<!-- end list -->

1.  **Clone o repositório:**

    ```bash
    git clone https://github.com/srmatheusmaciel/feriado-api.git
    cd feriado-api
    ```

2.  **Compile e execute com o Maven:**

    ```bash
    ./mvnw spring-boot:run
    ```

    *(No Windows, use `mvnw.cmd spring-boot:run`)*

A API estará disponível em `http://localhost:8081`.

-----

## Documentação da API

A API expõe um único endpoint para a verificação de feriados.

### Verificar Feriado

Verifica se uma data específica é um feriado nacional.

  * **Endpoint**: `GET /api/feriados/verificar`

  * **Query Parameter**:

      * `data` (obrigatório): A data a ser verificada no formato `AAAA-MM-DD`.

  * **Exemplo de Requisição**:

    ```
    GET http://localhost:8081/api/feriados/verificar?data=2025-12-25
    ```

  * **Exemplo de Resposta de Sucesso (200 OK) para um feriado:**

    ```json
    {
        "isHoliday": true,
        "holidayName": "Natal"
    }
    ```

  * **Exemplo de Resposta de Sucesso (200 OK) para um dia normal:**

    ```json
    {
        "isHoliday": false,
        "holidayName": null
    }
    ```
