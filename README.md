# 📋 Gerenciador de Tarefas

---

Um sistema completo de gerenciamento de tarefas desenvolvido em Java com interface de console, operações CRUD completas e persistência de dados em arquivo JSON.
---

## ✨ Funcionalidades

- **🆕 Criar Tarefas** - Adicionar novas tarefas com título, descrição e prioridade
- **�� Listar Tarefas** - Visualizar todas as tarefas cadastradas
- **�� Buscar Tarefas** - Encontrar tarefas específicas por ID
- **✏️ Atualizar Tarefas** - Modificar informações de tarefas existentes
- **��️ Excluir Tarefas** - Remover tarefas do sistema
- **�� Persistência Automática** - Salva dados automaticamente em arquivo JSON
- **📊 Estatísticas** - Contadores de tarefas pendentes e concluídas

---

## 🏗️ Estrutura do Projeto

`GerenciadorTarefas/
├── src/
│ ├── Tarefa.java # Modelo da tarefa
│ ├── GerenciadorTarefasLogic.java # Lógica de negócio e persistência
│ └── GerenciadorTarefas.java # Menu principal e interface
├── lib/
│ └── gson-2.10.1.jar # Biblioteca para manipulação JSON
└── tarefas.json # Arquivo de dados (criado automaticamente)`

---

## 🎯 Características das Tarefas

Cada tarefa possui os seguintes atributos:
- **ID** - Identificador único automático
- **Título** - Nome da tarefa
- **Descrição** - Detalhes da tarefa
- **Status** - Pendente, Em andamento ou Concluída
- **Data de Criação** - Data e hora de criação automática
- **Data de Conclusão** - Data e hora de conclusão (quando aplicável)
- **Prioridade** - Nível de 1 a 5 (1 = baixa, 5 = alta)

---

## Como Executar

### Pré-requisitos
- Java JDK 8 ou superior
- Eclipse IDE (recomendado)

### Passos para Execução
1. Clone este repositório
2. Abra o projeto no Eclipse
3. Execute a classe `GerenciadorTarefas.java`
4. Use o menu numérico para navegar pelas opções

---

## 📱 Interface do Sistema
```
=== Gerenciador de Tarefas ===
1. Criar tarefa
2. Listar tarefas
3. Buscar tarefa por ID
4. Atualizar tarefa
5. Excluir tarefa
6. Salvar tarefas
0. Sair
```
---

## 💾 Persistência de Dados

- **Formato:** Arquivo JSON (`tarefas.json`)
- **Salvamento Automático:** Após cada operação de criação, atualização ou exclusão
- **Carregamento Automático:** Ao iniciar o programa
- **Localização:** Raiz do projeto

---

## 🛠️ Tecnologias Utilizadas

- **Java** - Linguagem principal
- **ArrayList** - Estrutura de dados para armazenamento em memória
- **Gson** - Biblioteca para manipulação de arquivos JSON
- **Scanner** - Leitura de entrada do usuário via console
- **LocalDateTime** - Manipulação de datas e horários

---

## 📁 Estrutura das Classes

### `Tarefa.java`
- Classe modelo com atributos, construtores, getters e setters
- Método `toString()` para exibição formatada

### `GerenciadorTarefasLogic.java`
- Implementação de todas as operações CRUD
- Gerenciamento de persistência em arquivo JSON
- Métodos auxiliares para estatísticas

### `GerenciadorTarefas.java`
- Interface principal com menu interativo
- Validação de entrada de dados
- Integração com a lógica de negócio

---

## 🔧 Operações CRUD

### Create (Criar)
- Validação de entrada obrigatória
- Geração automática de ID e data de criação
- Salvamento automático após criação

### Read (Ler)
- Listagem de todas as tarefas
- Busca por ID específico
- Filtros por status

### Update (Atualizar)
- Atualização parcial (campos opcionais)
- Validação de dados de entrada
- Salvamento automático após atualização

### Delete (Excluir)
- Exclusão por ID
- Confirmação de operação
- Salvamento automático após exclusão

---

## 📊 Funcionalidades Extras

- **Contadores automáticos** de tarefas totais, pendentes e concluídas
- **Validação de entrada** para evitar dados inválidos
- **Tratamento de erros** com mensagens informativas
- **Interface responsiva** com feedback visual
- **Persistência robusta** com tratamento de exceções

---

## 👨‍💻 Autor

Desenvolvido como projeto de estudo em Java com foco em:
- Programação orientada a objetos
- Estruturas de dados
- Persistência de dados
- Interface de console
- Operações CRUD

---

⭐ **Se este projeto te ajudou, considere dar uma estrela!**

