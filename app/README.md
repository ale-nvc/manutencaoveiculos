# Sistema de Controle de Manutenção de Veículos

Aplicativo móvel desenvolvido em **Android Studio (Java)** integrado ao banco de dados relacional **MySQL**, voltado ao gerenciamento, acompanhamento preventivo e rastreabilidade do histórico de manutenções de veículos particulares e pequenas frotas.

Projeto acadêmico da disciplina de **Programação Móvel** do curso de **Ciência da Computação** do **Instituto Federal do Pará (IFPA) – Campus Tucuruí**.

### Equipe
- **Discentes:** Alessandra Navegante Corrêa e Hudson Henrique Bogarim Brito
- **Docente:** Landry Pereira da Silva

---

## Funcionalidades Principais

- **Autenticação e cadastro de usuário** (isolamento dos veículos por proprietário)
- **Cadastro e listagem de veículos** (placa, marca, modelo, ano, tipo, combustível e quilometragem atual)
- **Cadastro de oficinas mecânicas** (com suporte a manutenções realizadas por conta própria, sem oficina vinculada)
- **Catálogo padronizado de serviços e peças** (com intervalos recomendados em km e em meses)
- **Registro de manutenções preventivas e corretivas** com múltiplos itens (relacionamento N:N), cálculo automático do **valor total**, atualização automática da **quilometragem do veículo** e projeção da **próxima revisão** (quilometragem e data)
- **Histórico detalhado por veículo** exibindo itens realizados, oficina, status e previsões preventivas

---

## Tecnologias Utilizadas

- **Linguagem e IDE:** Java (Java 11) no Android Studio
- **Configuração Android:** `compileSdk 36`, `targetSdk 36`, `minSdk 26`, XML Views e Material Components
- **Banco de Dados:** MySQL Server 8.0.46 e MySQL Workbench (porta local `3307` nos testes)
- **Conexão e Concorrência:** JDBC (`mysql:mysql-connector-java:5.1.49`), `ExecutorService` e `runOnUiThread`
- **Modelagem de Dados:** brModelo (Diagrama Conceitual DER e Modelo Lógico Relacional)

---

## Arquitetura e Estrutura de Pacotes

O código-fonte em `app/src/main/java/com/ifpa/manutencaoveiculos/` está organizado por responsabilidade (aplicando o **SRP** do SOLID e boas práticas inspiradas na **Lei de Demeter**):

```text
com.ifpa.manutencaoveiculos/
├── database/       # Conexão JDBC com o MySQL (ConexaoMySQL.java.example)
├── model/          # Entidades de domínio (Usuario, Veiculo, Oficina, ServicoPeca, Manutencao, ItemManutencao)
├── repository/     # Acesso a dados e instruções SQL (PreparedStatement e transações)
├── service/        # Regras de negócio (PreventivaService: cálculo de próximas revisões)
└── ui/             # 8 Activities correspondentes aos layouts em res/layout/
```

**Telas (`ui/`):** `LoginActivity`, `CadastroUsuarioActivity`, `MainActivity`, `CadastroVeiculoActivity`, `OficinaActivity`, `ServicoPecaActivity`, `HistoricoManutencaoActivity` e `RegistroManutencaoActivity`.

No salvamento de uma manutenção (`ManutencaoRepository`), é utilizada transação manual (`setAutoCommit(false)` com `rollback` em caso de erro) para garantir que o cabeçalho (`Manutencao`), os itens (`Item_Manutencao`) e a atualização da quilometragem do veículo sejam gravados de forma atômica.

---

## Banco de Dados (`controle_manutencao_veiculos`)

O modelo relacional é composto por 6 tabelas:

- **`Usuario`**: dados cadastrais e login dos proprietários
- **`Veiculo`**: veículos vinculados a um único usuário (`fk_Usuario_id_user`)
- **`Oficina`**: estabelecimentos prestadores de serviço
- **`Manutencao`**: eventos preventivos ou corretivos vinculados ao veículo e, opcionalmente, a uma oficina (`fk_Oficina_id_oficina` permite `NULL`)
- **`Servico_Peca`**: catálogo de serviços/peças com intervalos padrão (`intervalo_km_padrao` e `intervalo_meses_padrao`)
- **`Item_Manutencao`**: tabela associativa que resolve o relacionamento N:N entre `Manutencao` e `Servico_Peca`, armazenando quantidade, valor unitário, garantia e previsões (`proxima_km_prevista` e `proxima_data_prevista`)

---

## Como Executar o Projeto

### 1. Pré-requisitos
- Android Studio instalado (JDK 11+)
- MySQL Server 8.0.x (com suporte ao plugin `mysql_native_password`)
- MySQL Workbench

### 2. Configurar o banco de dados
1. Abra o **MySQL Workbench** conectado ao seu servidor MySQL local.
2. Execute o script SQL localizado em `database/controle_manutencao_veiculos.sql` para criar o banco e as 6 tabelas.
3. Para compatibilidade com o driver JDBC `mysql-connector-java:5.1.49`, configure a autenticação nativa do seu usuário (ajuste a senha conforme o seu ambiente):
   ```sql
   ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY 'sua_senha';
   FLUSH PRIVILEGES;
   ```
   *(Para testar em celular físico na mesma rede Wi-Fi, crie/libere o usuário remoto `'root'@'%'` e abra a porta do MySQL no Firewall do Windows.)*

### 3. Configurar as credenciais no projeto
1. Clone o repositório usando a URL disponível no botão **Code** aqui no GitHub.
2. Na pasta `app/src/main/java/com/ifpa/manutencaoveiculos/database/`, faça uma cópia de `ConexaoMySQL.java.example` e renomeie para **`ConexaoMySQL.java`**.
3. Preencha as constantes do arquivo:
    - `HOST`: `"10.0.2.2"` para o emulador Android ou o **IPv4 do computador** para celular físico na mesma rede Wi-Fi.
    - `PORTA`: porta do seu MySQL Server (`"3307"` ou `"3306"`).
    - `USUARIO` e `SENHA`: credenciais do seu banco local.

### 4. Compilar e rodar
1. Abra a pasta do projeto no **Android Studio**.
2. Clique em **Sync Now** para baixar as dependências do Gradle.
3. Selecione o emulador ou o celular físico (com Depuração USB ativa) e clique em **Run**.

---

## Aviso de Segurança e Limitações Atuais

- Este projeto tem **finalidade exclusivamente acadêmica** e foi projetado para demonstração em rede local.
- As credenciais reais do banco não são versionadas no repositório (o arquivo `ConexaoMySQL.java` está no `.gitignore`).
- Nesta primeira versão, a comunicação ocorre diretamente via JDBC a partir do aplicativo e as senhas de usuário ainda não utilizam *hash* criptográfico.

## Melhorias Futuras

- Migrar a persistência para uma **API REST** intermediária (eliminando conexão JDBC direta do dispositivo ao SGBD)
- Aplicar *hash* seguro nas senhas de usuário
- Adicionar persistência local *offline* (Room/SQLite) com sincronização remota
- Concluir a extração de interfaces de repositório (`ISP`/`DIP`) e regras extensíveis de alerta (`OCP`)
- Implementar notificações automáticas de revisão e exportação do histórico em PDF