# Factory Method Pattern

Este projeto demonstra a implementação do **Padrão de Projeto Factory Method** em Java, utilizando diferentes formas de pagamento como exemplo.

## 📖 Sobre o padrão
O **Factory Method** é um padrão criacional que define uma interface para criar objetos, mas permite que as subclasses decidam qual classe instanciar.  
Ele promove o **desacoplamento** entre a criação e o uso dos objetos.

## 🛠️ Estrutura do projeto
- `IPagamento.java` → Interface comum para todos os tipos de pagamento.
- `PagamentoCartao.java` → Implementação de pagamento com cartão.
- `PagamentoBoleto.java` → Implementação de pagamento com boleto.
- `PagamentoPix.java` → Implementação de pagamento via Pix.
- `PagamentoDinheiro.java` → Implementação de pagamento em dinheiro.
- `PagamentoFactory.java` → Fábrica responsável por criar instâncias de pagamento.
- `Main.java` → Classe principal para executar exemplos.

  ***DIAGRAMA DE CLASSES***

<img width="1581" height="845" alt="Factory method" src="https://github.com/user-attachments/assets/2c7874d4-7b57-484a-8b8b-3493428386af" />

## 📂 Exemplo de uso
```java
PagamentoFactory factory = new PagamentoFactory();
IPagamento pagamento = factory.criarPagamento("cartao");
pagamento.processar();

🎯 Benefícios
Desacoplamento entre criação e uso dos objetos.

Facilidade para adicionar novos tipos de pagamento sem alterar código existente.

Maior flexibilidade e extensibilidade.

