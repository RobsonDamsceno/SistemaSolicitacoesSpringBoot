# Exercício 2 — Sistema Web de Solicitações

Aplicação acadêmica simples feita com Java 8, Servlet, JSP e JavaBeans. Os dados ficam em memória durante a execução (não utiliza banco de dados), mantendo o escopo adequado para um exercício de aproximadamente 24 horas.

## Como executar no Eclipse
1. Extraia o ZIP.
2. No Eclipse, escolha **File > Import > Existing Maven Projects** e selecione a pasta `Exercicio_2_Sistema_Solicitacoes`.
3. Aguarde o Maven baixar a dependência `javax.servlet-api`.
4. Configure o Apache Tomcat 9 no Eclipse (compatível com `javax.servlet`).
5. Clique com o botão direito no projeto > **Run As > Run on Server**.
6. Acesse `http://localhost:8080/sistema-solicitacoes/`.

## Funcionalidades
- Cadastrar solicitação com nome, e-mail, título, categoria e prioridade.
- Validar campos obrigatórios e formato básico do e-mail.
- Exibir as solicitações cadastradas.
- Tratar erros de validação com mensagem na página.

## Conceitos de orientação a objetos utilizados
- **Encapsulamento:** atributos privados e métodos getters/setters.
- **Herança:** `Solicitante` herda de `Pessoa`; `Solicitacao` herda de `Registro`.
- **Abstração:** `Pessoa` e `Registro` são classes abstratas.
- **Interface:** `Validavel` define o método `validar()`.
- **Polimorfismo:** o serviço recebe um objeto `Validavel` e chama `validar()` sem depender da implementação concreta.
- **Associação:** `Solicitacao` possui uma referência para `Solicitante`.
- **Separação de responsabilidades:** Servlet controla a requisição, Service contém a regra de negócio, Model representa os dados e JSP apresenta as telas.

## Estrutura
- `model`: classes de domínio e JavaBeans.
- `service`: regras de negócio e armazenamento temporário.
- `exception`: exceção de validação.
- `controller`: Servlet.
- `webapp`: páginas JSP e CSS.

Observação: os dados são armazenados em uma lista estática e serão apagados quando a aplicação for reiniciada.
