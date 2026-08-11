# Sistema PDV

Sistema de **Ponto de Venda (PDV)** desenvolvido em Java, com foco em programação orientada a objetos (POO), herança, polimorfismo, encapsulamento e organização de diferentes formas de pagamento.

## Sobre o projeto

O Sistema PDV simula operações básicas de uma loja, permitindo:

* Cadastro de funcionários;
* Cadastro de gerente e operador de caixa;
* Abertura e fechamento do caixa;
* Realização de pagamentos;
* Consulta dos pagamentos registrados;
* Geração de relatório de vendas;
* Tratamento de diferentes modalidades de pagamento.

O projeto utiliza uma aplicação de console e não possui banco de dados ou interface gráfica.

## Tecnologias utilizadas

* **Java 8**
* **NetBeans / Apache Ant**
* Programação Orientada a Objetos (POO)
* `ArrayList` para armazenamento dos dados em memória

## Formas de pagamento

O sistema permite realizar pagamentos utilizando:

1. PIX
2. Boleto
3. Cartão de débito
4. Cartão de crédito à vista
5. Cartão de crédito parcelado

## Conceitos de POO aplicados

* **Encapsulamento:** atributos privados acessados por getters e setters.
* **Herança:** `Gerente` e `OperadorCaixa` herdam de `Funcionario`; modalidades de pagamento herdam de `Pagamento` ou `Cartao`.
* **Polimorfismo:** métodos como `realizarPagamento()` e `mostrarPagamento()` são sobrescritos pelas subclasses.
* **Abstração:** comportamentos comuns ficam concentrados nas classes base.

## Como executar

### NetBeans

1. Abra o projeto no NetBeans.
2. Selecione a pasta `Sistema_pdv`.
3. Execute o projeto pela classe principal:

```text
sistemapdv.SistemaPDV
```

### Linha de comando

Na raiz do projeto:

```bash
ant
```

Depois:

```bash
java -jar dist/sistemaPDV.jar
```

## Limitações atuais

* Não utiliza banco de dados;
* Não possui interface gráfica;
* Os dados são perdidos ao encerrar o programa;
* O sistema de login ainda não possui autenticação real;
* Não há integração com meios de pagamento reais;
* Os testes automatizados ainda são limitados.

## Possíveis melhorias

* Implementação de banco de dados;
* Sistema de login e controle de acesso;
* Interface gráfica ou aplicação web;
* Persistência de funcionários e vendas;
* Histórico de vendas;
* Cancelamento e estorno de pagamentos;
* Testes unitários;
* Tratamento de exceções;
* Geração de relatórios mais completos.

## Autor

Henrique Michel Rodrigues.

## Licença

Este projeto não possui uma licença de software definida no momento. Realizado para fins de estudo do técnico de TI ULBRA.
