# Sistema de Gerenciamento de Clientes e Contatos

## Projeto Integrador

**Desenvolvido por:** Gabriel de Sousa Duarte

## Sobre o projeto

Este projeto foi desenvolvido como parte do **Projeto Integrador**, com o objetivo de aplicar os conhecimentos adquiridos durante o curso por meio da criação de um sistema de gerenciamento de clientes e seus respectivos contatos, utilizando a linguagem Java.

O sistema permite cadastrar, consultar, alterar, ativar e inativar registros, além de gerar relatórios com informações sobre os clientes e seus contatos.

## Tecnologias utilizadas

- **Java** – linguagem de programação utilizada no desenvolvimento.
- **CSV** – arquivos utilizados para carregar os dados do sistema.
- **Matrizes** – estruturas utilizadas para armazenar e manipular os registros.

## Funcionalidades

### 1. Gerenciamento de clientes

- Cadastrar novos clientes.
- Listar clientes ativos.
- Consultar cliente pelo código.
- Alterar informações de clientes.
- Inativar clientes.
- Ativar clientes.
- Listar clientes inativos.
- Ordenar clientes por nome.

### 2. Gerenciamento de contatos

- Cadastrar contatos vinculados aos clientes.
- Listar contatos ativos.
- Consultar contatos de um cliente específico.
- Alterar tipo e valor do contato.
- Inativar contatos.
- Ativar contatos.
- Listar contatos inativos.

### 3. Relatórios

**Clientes e quantidade de contatos:**
- Exibe os clientes ativos e a quantidade de contatos ativos vinculados a cada um.
- Apresenta o total de clientes e contatos ativos.

**Sumarização de dados:**
- Total de clientes ativos.
- Total de contatos ativos.
- Média de contatos por cliente.
- Quantidade de clientes ativos sem contato.

## Estrutura do projeto

| Arquivo | Descrição |
|---|---|
| `Main.java` | Inicialização do sistema e menu principal. |
| `Clientes.java` | Funcionalidades de gerenciamento de clientes. |
| `Contatos.java` | Funcionalidades de gerenciamento de contatos. |
| `Relatorios.java` | Geração dos relatórios e sumarização dos dados. |
| `Utils.java` | Métodos auxiliares utilizados pelas demais classes. |
| `clientes.csv` | Arquivo com os dados dos clientes. |
| `contatos.csv` | Arquivo com os dados dos contatos. |

## Organização dos dados

O sistema utiliza matrizes de Strings para armazenar os registros durante a execução.

**Clientes:**
- Código
- Nome
- CPF/CNPJ
- Data de nascimento
- Sexo
- Cidade
- Estado
- Status

**Contatos:**
- Código do contato
- Código do cliente
- Tipo
- Valor
- Status

O código do cliente é utilizado para relacionar os contatos aos respectivos clientes.

## Como executar

1. Tenha o Java instalado no computador.
2. Abra o projeto em uma IDE, como Eclipse, IntelliJ IDEA ou VS Code.
3. Certifique-se de que os arquivos CSV estejam disponíveis no diretório esperado pelo programa.
4. Execute a classe `Main.java`.
5. Utilize o menu apresentado no terminal para acessar as funcionalidades.

Caso utilize o terminal, compile os arquivos Java:

```bash
javac *.java
```

Depois, execute:

```bash
java Main
```

## Considerações finais

O desenvolvimento deste Projeto Integrador possibilitou colocar em prática conceitos fundamentais da programação em Java, como estruturas condicionais, estruturas de repetição, métodos, matrizes, manipulação de arquivos e organização do código em classes.

O sistema reúne operações de cadastro, consulta, alteração e controle de registros, além da geração de relatórios para facilitar a visualização e análise das informações.

---

**Autor:** Gabriel de Sousa Duarte

**Projeto:** Projeto Integrador
