# Portal Site CC - Sistema de Gerenciamento de Vendas

## 🚀 Status do Projeto: Integração de Serviços e Notificações

Este projeto acadêmico tem como objetivo simular um ecossistema de vendas completo, integrando lógica de banco de dados e serviços Java atendendo aos requisitos listados pelo professor como:

* Cadastro de usuário
* Cadastro de cliente
* Envio de notificações

**(Tema)** Controle de envio de mensagens por clientes e tipos de mensagens (Notificações).

---

### 🛠️ O que foi feito até agora
O sistema já conta com uma infraestrutura robusta:

1. **Camada de Banco de Dados (MySQL):**
   - **Trigger `tg_baixa_estoque`:** Implementação de um gatilho automático. Assim que um pedido é inserido, o MySQL subtrai a quantidade do estoque de produtos. Isso garante a integridade dos dados (propriedades ACID).

2. **Camada de Repositório (Spring Data JPA):**
   - Uso de interfaces que estendem o `JpaRepository` para comunicação com o MySQL sem necessidade de escrever SQL manual para operações básicas.

3. **Camada de Serviço (Regras de Negócio):**
   - **NotificacaoService.java:** Serviço especializado em disparar e-mails (simulados via console), aplicando o Princípio da Responsabilidade Única.
   - **PedidoService.java:** Gerente do fluxo de venda.

---

### 🔄 Fluxo da Transação
Para entender como o sistema processa uma venda:
1. O cliente envia uma requisição `POST` via JSON.
2. O `PedidoController` recebe os dados e repassa para o `PedidoService`.
3. O `PedidoService` persiste o novo pedido no banco de dados.
4. **Gatilho de Estoque:** A Trigger `tg_baixa_estoque` é disparada automaticamente pelo MySQL, garantindo a atualização do inventário.
5. **Comunicação:** O sistema dispara, de forma síncrona, as notificações para o Usuário e para o Vendedor.



---

### 🛠️ Desafios Técnicos Resolvidos
* **Conflito de Bancos de Dados:** Ajuste na configuração do `application.properties` para garantir a conexão correta com o banco `aula_trigger`.
* **Integridade Referencial:** Solução de erros de chaves estrangeiras (`FOREIGN KEY`) utilizando `SET FOREIGN_KEY_CHECKS = 0` para permitir a recriação segura das tabelas.
* **Sincronia JPA:** Ajuste nas entidades para garantir que o mapeamento (`@Column`, `@JoinColumn`) refletisse fielmente a estrutura criada via SQL.

---

### 🔄 Evolução: A Alteração no PedidoService.java
O `PedidoService` foi atualizado para utilizar **Injeção de Dependência** do `NotificacaoService`.

**Por que essa alteração foi importante?**
* **Orquestração de Tarefas:** O banco de dados cuida do estoque (Trigger), mas o Java agora assume a responsabilidade de avisar o mundo externo sobre a venda.
* **Manutenibilidade:** Ao separar as notificações em um serviço próprio, o código fica mais limpo e profissional (nível Júnior de Elite).

---

### 🔮 Próximos Passos
* **Persistência de Logs:** Salvar o histórico de notificações enviadas em uma tabela de log.
* **Tratamento de Exceções:** Criar uma classe `@ControllerAdvice` para retornar mensagens de erro mais amigáveis ao usuário final.
* **Validação de Dados:** Implementar `@Valid` com `Bean Validation` para garantir que campos obrigatórios não cheguem vazios.