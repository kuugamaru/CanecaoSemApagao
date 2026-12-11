# CanecãoSemApagão — Sistema de Gestão de Ocorrências

Este projeto implementa um sistema web completo para o registro, acompanhamento e gerenciamento de problemas urbanos (como iluminação pública, buracos e falta de água). 

A aplicação utiliza **Java** com o framework **Spring Boot** para expor uma API REST, **SQLite** para persistência dos dados e **HTML/CSS/JavaScript** para a interface do usuário. O sistema possui autenticação, permitindo que cidadãos registrem problemas e acompanhem o status, enquanto gestores podem visualizar as demandas.

---

## Funcionalidades

### Usuário (Cidadão)
- **Cadastro e Login:** Criação de conta segura com hash de senha.
- **Registro de Ocorrências:** Formulário para descrever problemas, escolher categoria e informar endereço.
- **Acompanhamento:** Visualização de todas as ocorrências registradas e status atualizado em tempo real.

### Gestor (Administrativo) (ainda a ser implementado)
- **Triagem:** Visualização das ocorrências para análise.
- **Atualização de Status:** Possibilidade de alterar o status da demanda (Aberta → Em Andamento → Resolvida).

### Sistema
- **API REST:** Comunicação eficiente entre o frontend (HTML/JS) e o backend (Java).
- **Banco de Dados Relacional:** Persistência robusta com chaves estrangeiras e integridade referencial.
- **Interface Responsiva:** Design limpo e adaptável para diferentes dispositivos.

---

## Tecnologias e Dependências

Para rodar o projeto, você precisará instalar:

1. **JDK 17 ou superior** (Java Development Kit) — *Obrigatório*
2. **Apache Maven 3.6+** — *Para gerenciar dependências e compilar*
3. **Driver JDBC SQLite** — *Incluído automaticamente pelo Maven*
4. **Biblioteca BCrypt** — *Para criptografia de senhas (incluída no `pom.xml`)*

---

# Arquitetura das Camadas
O projeto segue o padrão MVC (Model-View-Controller) com a camada DAO, separando claramente o que é lógica de negócio, dados e interface:

- Modelos (models)
São as classes que representam os dados do sistema. Elas mapeiam as tabelas do banco de dados para objetos Java:

Usuario: Dados do cidadão (nome, email, senha criptografada).
Gestor: Dados do administrador (nome, setor responsável).
Ocorrencia: Dados do problema (descrição, categoria, endereço, status e usuário responsável).
- DAOs (dao)
São as classes que falam diretamente com o banco de dados. Elas realizam as operações CRUD (Create, Read, Update, Delete):

UsuarioDAO, GestorDAO, OcorrenciaDAO: Cada um cuida de salvar, buscar, atualizar e excluir os registros do seu respectivo modelo no banco SQLite.
- Controllers (controller)
São os "porteiros" da aplicação. Eles recebem as requisições da internet (HTML/JS) e chamam os DAOs para fazer o trabalho:

HomeController: Mostra a página inicial.
AuthController: Cuida do registro de contas e verificação de login (autenticação).
OcorrenciaController, UsuarioController, GestorController: Expor as listas e cadastros para que o HTML consiga mostrar os dados na tela.
- Serviço deAuth (service)
AuthService: Classe dedicada à segurança. Ela é responsável por transformar a senha digitada em um código ilegível (hash) antes de salvar, garantindo que senhas nunca fiquem salvas em texto puro no banco de dados.

---

## Instalação

### 1. Clonar o repositório
```bash
git clone https://github.com/seu-usuario/gestao-ocorrencias.git
cd gestao-ocorrencias
```

### 2. Verificar dependências
O projeto utiliza Maven. As dependências estão definidas no arquivo `pom.xml`:
- `spring-boot-starter-web`
- `sqlite-jdbc`
- `jbcrypt`

O Maven baixará automaticamente tudo que é necessário na primeira compilação.

---

## Como Rodar o Projeto

### Passo 1: Compilar o projeto
No terminal, na raiz do projeto, execute:
```bash
mvn clean compile
```
*(Isso garante que não há erros de sintaxe antes de iniciar)*

### Passo 2: Iniciar o servidor
Rode o comando abaixo para iniciar o Spring Boot:
```bash
mvn spring-boot:run
```

O servidor iniciará automaticamente em:
- **URL Local:** `http://localhost:8080`
- **Banco de Dados:** O arquivo `database/ocorrencias.db` será criado automaticamente na primeira execução.

### Passo 3: Acessar o sistema
Abra seu navegador e acesse:
- **Página Inicial:** `http://localhost:8080`
- **Login:** `http://localhost:8080/login.html`
- **Registro:** `http://localhost:8080/registrar.html`

---

## Acessando pela Rede Local (Intranet)

Para permitir que outros computadores na mesma rede Wi-Fi acessem o sistema:

1. **Descubra o IP do seu PC:**
   - No terminal (CMD ou PowerShell), execute:
     ```cmd
     ipconfig
     ```
   - Procure por "Endereço IPv4" (ex: `192.168.1.50`).

2. **Configurar o Spring Boot:**
   - O arquivo `src/main/resources/application.properties` já deve conter:
     ```properties
     server.address=0.0.0.0
     server.port=8080
     ```

3. **Liberar a porta no Firewall (Windows):**
   - Abra o PowerShell como **Administrador** e execute:
     ```powershell
     netsh advfirewall firewall add rule name="Spring Boot 8080" dir=in action=allow protocol=TCP localport=8080
     ```

4. **Acesso:**
   - Outros dispositivos na mesma rede podem acessar via:
     ```
     http://192.168.1.50:8080
     ```
   *(Substitua `192.168.1.50` pelo IP do seu computador)*

---

## Estrutura do Projeto

```
src/main/java/com/seuprojeto/
├── Application.java          # Ponto de entrada do Spring Boot
├── controller/               # Controladores REST (recebem requisições HTTP)
│   ├── HomeController.java
│   ├── AuthController.java   # Login e Registro
│   ├── OcorrenciaController.java
│   ├── UsuarioController.java
│   └── GestorController.java
├── dao/                      # Acesso ao banco de dados
│   ├── OcorrenciaDAO.java
│   ├── UsuarioDAO.java
│   └── GestorDAO.java
├── models/                   # Entidades de domínio
│   ├── Ocorrencia.java
│   ├── Usuario.java
│   └── Gestor.java
├── service/                  # Lógica de negócio (ex: hash de senha)
│   └── AuthService.java
└── database/
    └── ConexaoBanco.java     # Gerenciamento de conexão com SQLite

src/main/resources/
├── static/                   # Arquivos estáticos (HTML, CSS, JS)
│   ├── index.html
│   ├── login.html
│   ├── registrar.html
│   ├── usuario.html
│   ├── styles.css
│   └── js/ocorrencias.js
└── database/schema.sql       # Criação das tabelas
```

---

## Licença

Este projeto é de uso educacional e pode ser modificado livremente.

--- 

### Dicas de Uso
- **Resetar o banco:** Para começar do zero, delete o arquivo `database/ocorrencias.db` e reinicie o Spring Boot.
- **Erros de compilação:** Se aparecer algum erro ao rodar, execute `mvn clean install` para forçar uma recompilação completa.
