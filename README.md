# ⚖️ Sistema de Gerenciamento - Escritório de Advocacia Zafani

## 📌 Sobre o Projeto
Este é um sistema de gerenciamento via terminal (CLI) desenvolvido em **Java**. O projeto simula o dia a dia de um escritório de advocacia, permitindo o cadastro de clientes, controle de status, motivos de contato e agendamento de consultas.

O objetivo principal deste repositório é colocar em prática e consolidar os fundamentos de **Programação Orientada a Objetos (POO)**. A complexidade do sistema está sendo escalada gradativamente para testar e aplicar novos conceitos à medida que são estudados.

## 🚀 Funcionalidades Atuais (Versão 1.0)
* **Menu Interativo:** Navegação via terminal utilizando a estrutura `do-while` e o `switch` moderno.
* **Cadastro de Clientes:** Coleta de dados básicos (nome, e-mail, telefone).
* **Gestão de Atendimento:** Registro do motivo do contato (Consultoria, Representação, etc.).
* **Agendamento:** Definição de datas para consultas.
* **Isolamento de Lógica:** Uso de métodos dedicados para manter o código `Main` limpo e modularizado.

## 🧠 Conceitos de Java Aplicados
* **Classes e Objetos:** Instanciação da classe `Cliente`.
* **Encapsulamento:** Uso de modificadores `private` e métodos `Getters` e `Setters` para proteger os dados.
* **Sobrecarga de Construtores:** Flexibilidade na criação de objetos com dados obrigatórios e opcionais.
* **Escopo de Variáveis:** Controle correto do ciclo de vida das variáveis dentro de blocos de execução.
* **Modularização:** Extração de rotinas (como o protocolo de cadastro) em métodos estáticos independentes.

## 🛠️ Tecnologias Utilizadas
* **Linguagem:** Java (JDK 17+)
* **Ambiente de Desenvolvimento:** Visual Studio Code
* **Entrada de Dados:** Classe `Scanner` (System.in)

## 🔜 Próximos Passos (Roadmap)
Conforme o projeto evoluir para se tornar um código mais "completo", as seguintes implementações estão planejadas:
- [ ] Implementação de **Herança** (ex: criar uma classe base `Pessoa` para `Cliente` e `Advogado`).
- [ ] Implementação de **Polimorfismo** para tratar diferentes tipos de serviços jurídicos.
- [ ] Validações de segurança (ex: impedir e-mails em branco ou formatos inválidos).
- [ ] Criação de arrays ou listas (`ArrayList`) para armazenar múltiplos clientes simultaneamente.

---
*Desenvolvido como projeto prático de estudos.*