# lavaJato
Projeto de lava jato com springbooot

## Softwares obrigatórios:
 - Java 17+

Confirme com:

```cmd
java -version
```


- Maven instalado

Teste com:

```cmd
mvn -v
```

Postman (ou Insomnia) — para testar as requisições.

Opcional mas recomendado:

IntelliJ IDEA ou VS Code com Extensões Java
Git (caso o projeto esteja versionado)

2. COMO RODAR O PROJETO

Existem DUAS formas. Escolha a mais fácil para você.

▶️ Método 1: Pelo IntelliJ (mais fácil)

- Abra o IntelliJ
- Clique em File → Open
- Selecione a pasta do seu projeto
- Aguarde o Maven baixar as dependências
- Navegue até:
```cmd
src/main/java/com/projeto/lavajato/LavaJatoApplication.java
```


Clique no botão RUN ▶️ em cima da classe.
- O projeto irá iniciar em:
```cmd
http://localhost:8080
```
## Método 2: Pelo terminal

Dentro da pasta do projeto:

1. Limpar e compilar
```cmd
mvn clean install
```
2. Rodar
```cmd
mvn spring-boot:run
```

3. COMO ACESSAR O H2

Abra o navegador e acesse:
```cmd
http://localhost:8080/h2-console
```
Configurações:
```cmd
Campo	Valor
JDBC URL	jdbc:h2:mem:testdb
Username	sa
Password	(deixe vazio)
```
- Clique em Connect.

# Populando o banco H2
```sql
INSERT INTO CLIENTE (NOME, TELEFONE, CPF) VALUES ('Lucas Cardoso', '99999-9999', '000.000.000-00');
INSERT INTO CLIENTE (NOME, TELEFONE, CPF) VALUES ('Maria Silva', '98888-8888', '111.111.111-11');

INSERT INTO VEICULO (MODELO, PLACA, DONO_ID) VALUES ('Gol', 'ABC-1234', 1);
INSERT INTO VEICULO (MODELO, PLACA, DONO_ID) VALUES ('Civic', 'XYZ-5678', 2);

INSERT INTO SERVICO (DESCRICAO, PRECO) VALUES ('Lavagem Completa', 120.0);
INSERT INTO SERVICO (DESCRICAO, PRECO) VALUES ('Polimento', 200.0);

INSERT INTO ATENDIMENTO (DATA, PAGO, CLIENTE_ID, FUNCIONARIO_ID, SERVICO_ID, VEICULO_ID)
VALUES ('2025-12-02', TRUE, 1, NULL, 1, 1);

INSERT INTO ATENDIMENTO (DATA, PAGO, CLIENTE_ID, FUNCIONARIO_ID, SERVICO_ID, VEICULO_ID)
VALUES ('2025-12-01', TRUE, 2, NULL, 2, 2);
```

```sql
SELECT 
    a.ID AS AtendimentoID,
    c.NOME AS Cliente,
    c.TELEFONE AS TelefoneCliente,
    v.MODELO AS Veiculo,
    v.PLACA AS PlacaVeiculo,
    s.DESCRICAO AS Servico,
    s.PRECO AS Preco,
    a.DATA AS DataAtendimento,
    f.NOME AS Funcionario
FROM ATENDIMENTO a
LEFT JOIN CLIENTE c ON a.CLIENTE_ID = c.ID
LEFT JOIN VEICULO v ON a.VEICULO_ID = v.ID
LEFT JOIN SERVICO s ON a.SERVICO_ID = s.ID
LEFT JOIN FUNCIONARIO f ON a.FUNCIONARIO_ID = f.ID
ORDER BY a.DATA DESC;
```

# Projeto funcionando 
![Springboot funcionando](./img/spring.png)

![H2](./img/h2.png)

![H2](./img/h2dba.png)
