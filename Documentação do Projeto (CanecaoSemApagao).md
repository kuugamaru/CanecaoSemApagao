# 📋 Sistema de Gestão de Ocorrências

Este projeto implementa um sistema em **Java** para o registro, análise e gerenciamento de ocorrências, estruturado sob os princípios da **Programação Orientada a Objetos (POO)** e o padrão arquitetural **DAO (Data Access Object)**.

---

## 🎯 Objetivo e Visão Geral do Processo

O sistema foi modelado para separar claramente as responsabilidades entre as **entidades de domínio** (regras e dados do negócio) e a **camada de persistência** (acesso e manipulação de dados). 

O fluxo lógico para chegar ao resultado final (resolução de uma ocorrência) segue o seguinte processo:
1. **Identificação e Registro:** Um `Usuario` identifica um problema e registra uma nova `Ocorrencia`.
2. **Persistência Inicial:** A `Ocorrencia` é enviada para a camada `OcorrenciaDAO`, que realiza o cadastro no banco de dados e retorna um identificador único (`id`).
3. **Triagem e Análise:** Um `Gestor`, vinculado a um setor específico, consulta as ocorrências pendentes por meio do DAO e realiza a análise técnica.
4. **Atualização e Conclusão:** Após a análise, o `Gestor` altera o estado da demanda, e o `OcorrenciaDAO` persiste essa atualização no sistema, fechando o ciclo de vida da ocorrência.

---

## 🏗️ Arquitetura e Princípios Aplicados

* **Encapsulamento (POO):** Todos os atributos das classes de modelo possuem visibilidade privada (`-`), garantindo a integridade dos dados e permitindo o acesso controlado apenas por meio de métodos públicos (`+`), como os *getters*.
* **Abstração e Coesão (POO):** Cada classe representa um conceito único do mundo real com responsabilidades bem definidas, evitando acoplamento desnecessário.
* **Padrão DAO (Data Access Object):** Isola toda a lógica de acesso a dados (SQL, conexões, etc.) na classe `OcorrenciaDAO`, permitindo que as regras de negócio evoluam independentemente da tecnologia de banco de dados utilizada.

---

## 📦 Detalhamento das Classes (Tópicos)

Abaixo está o detalhamento de cada classe presente no diagrama UML e seu papel no processo do sistema:

### 1. `Usuario` (Entidade de Domínio)
Representa o cidadão ou solicitante que origina a demanda no sistema.
* **Finalidade no Processo:** É o ponto de partida do fluxo. Sem a ação de registro do usuário, não há demanda a ser tratada.
* **Relacionamento:** Possui uma associação `1` para `0..*` (*registra*) com `Ocorrencia`, indicando que um usuário pode registrar zero ou várias ocorrências.
* **Atributos:**
  * `- id : int` — Identificador único do usuário.
  * `- nome : String` — Nome completo do solicitante.
  * `- email : String` — Contato eletrônico para notificações.
* **Métodos:**
  * `+ getId()`, `+ getNome()`, `+ getEmail()` — Métodos de acesso para leitura segura dos dados encapsulados.

---

### 2. `Gestor` (Entidade de Domínio / Ator Administrativo)
Representa o agente administrativo ou técnico responsável por avaliar e dar andamento às demandas registradas.
* **Finalidade no Processo:** Atua na etapa intermediária e final, garantindo que as ocorrências sejam direcionadas ao setor correto e tenham seu progresso atualizado.
* **Relacionamento:** Possui uma associação `1` para `0..*` (*gerencia*) com `Ocorrencia`, indicando que um gestor pode administrar múltiplas ocorrências.
* **Atributos:**
  * `- id : int` — Identificador único do gestor.
  * `- nome : String` — Nome do responsável.
  * `- setorResponsavel : String` — Departamento ou área de atuação (ex.: Infraestrutura, Saúde, Segurança).
* **Métodos:**
  * `+ analisarOcorrencia()` — Representa a regra de negócio de avaliação da viabilidade e prioridade da demanda.
  * `+ atualizarStatus()` — Método responsável por modificar o estágio atual da ocorrência (ex.: *Aberta* $\rightarrow$ *Em Análise* $\rightarrow$ *Concluída*).

---

### 3. `Ocorrencia` (Entidade Central de Negócio)
É o objeto principal que trafega por todas as camadas do sistema, centralizando as informações do problema relatado.
* **Finalidade no Processo:** Serve como o elo entre o `Usuario` (quem pede), o `Gestor` (quem resolve) e o `OcorrenciaDAO` (onde fica salvo).
* **Atributos:**
  * `- id : int` — Código único gerado no momento do cadastro.
  * `- descricao : String` — Detalhamento do problema ocorrido.
  * `- categoria : String` — Classificação do tipo de ocorrência.
  * `- endereco : String` — Localização geográfica ou física do ocorrido.
  * `- status : String` — Estado atual do atendimento.
* **Métodos:**
  * `+ getId()`, `+ getDescricao()`, `+ getCategoria()`, `+ getEndereco()`, `+ getStatus()` — Fornecem acesso controlado aos estados do objeto para exibição ou persistência.

---

### 4. `OcorrenciaDAO` (Camada de Persistência)
Classe especializada na comunicação entre a aplicação Java e a fonte de dados (Banco de Dados Relacional, Arquivo, etc.).
* **Finalidade no Processo:** Garante que as ações realizadas em memória pelos usuários e gestores sejam permanentemente armazenadas e recuperáveis.
* **Relacionamento:** Possui uma dependência direta (*acessa dados*) com a classe `Ocorrencia`, manipulando instâncias desse objeto.
* **Métodos (Operações CRUD):**
  * `+ cadastrar(ocorrencia) : int` — Recebe um objeto `Ocorrencia`, insere no banco de dados e retorna o `int` correspondente ao `id` gerado.
  * `+ consultar() : List<Ocorrencia>` — Busca os registros armazenados e os converte em uma lista tipada de objetos (`List<Ocorrencia>`) para serem analisados pelo `Gestor`.
  * `+ atualizar(ocorrencia) : boolean` — Recebe uma `Ocorrencia` com dados modificados (como um novo `status`) e atualiza o registro no banco, retornando `true` em caso de sucesso.

---

## 📁 Estrutura Sugerida de Pacotes (Java)

Para refletir fielmente o diagrama em um projeto Java organizado, recomenda-se a seguinte estrutura de diretórios:

```text
src/
└── br/com/sistemaocorrencias/
    ├── model/
    │   ├── Usuario.java
    │   ├── Gestor.java
    │   └── Ocorrencia.java
    ├── dao/
    │   └── OcorrenciaDAO.java
    └── app/
        └── Main.java
```

## 🛠️ Tecnologias Recomendadas
* **Linguagem:** Java (JDK 17 ou superior)
* **Persistência:** JDBC (Java Database Connectivity)
* **Banco de Dados:** MySQL ou PostgreSQL