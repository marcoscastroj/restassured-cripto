# restassured-cripto

Projeto de testes de integração/contrato para a API "cripto" (Spring Boot) usando RestAssured e JUnit 5. Os testes cobrem autenticação, registro, histórico e endpoints de jogo (MD1, MD3, MD5).

## Visão geral
- Testes escritos em Java com RestAssured.
- Relatórios e anotações com Allure (anotações presentes nos testes).
- A API alvo é um serviço Spring Boot chamado `cripto` — é necessário executar essa API localmente para que os testes funcionem.

## Pré-requisitos
- Java 21
- Maven
- Git

## Estrutura relevante
- src/test/java/... : testes automatizados (Login, Register, Game, History)
- src/main/java/com/unifacisa/rest/spec/BaseSpec.java : configuração base do RestAssured (URI, porta)
- src/main/resources/credentials-teste.properties : credenciais de teste modificáveis

## Configuração antes de rodar
1. Verifique o arquivo `src/main/resources/credentials-teste.properties` e ajuste as credenciais se necessário.
2. Confirme que `BaseSpec.setUp()` aponta para a URL/porta corretas. Por padrão está:
   - Base URI: http://127.0.0.1
   - Porta: 8080
   (Se sua API rodar em outra porta/host, ajuste `BaseSpec.java`.)

## Rodando a API "cripto" (repo no seu GitHub)
Este projeto depende da API Spring Boot chamada `cripto` que está no GitHub. Antes de executar os testes:

1. Clone o repositório `cripto` do meu Github

2. Entre na pasta e construa/execute:
   - Via Maven:
     - cd cripto
     - mvn clean install
     - mvn spring-boot:run
     - 
3. Garanta que a API esteja acessível em http://127.0.0.1:8080 (ou atualize BaseSpec conforme citado acima).

## Executando os testes
No diretório deste projeto (`restassured-cripto`):

- Executar todos os testes:
  - mvn test

- Gerar relatório Allure (se desejar e tiver o plugin configurado):
  - mvn test
  - mvn allure:serve (ou mvn allure:report conforme configuração)

## Observações
- O arquivo `credentials-teste.properties` contém credenciais de exemplo — modifique conforme necessário.
- Se preferir rodar a API em outra máquina/porta, atualize `BaseSpec.setUp()`.

## Ajuda / Referência
- Repo da API: https://github.com/marcoscastroj/cripto
- BaseSpec para alterar host/porta: `src/main/java/com/unifacisa/rest/spec/BaseSpec.java`
- Arquivo de credenciais: `src/main/resources/credentials-teste.properties`


