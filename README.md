# Desafio - Componentes e Injeção de Dependência (Spring Boot)

Este projeto faz parte da formação **Desenvolvedor Moderno** (DevSuperior) e implementa um sistema para cálculo do **valor total de um pedido**, aplicando desconto e frete.  
O objetivo principal é praticar **injeção de dependência** com o Spring Boot.

---

## 🚀 Tecnologias
- Java 21
- Spring Boot 3
- Maven

---

## 📋 Regras de negócio

O valor total do pedido é calculado aplicando o desconto ao valor básico e somando o frete.

| Valor básico (sem desconto) | Frete   |
|-----------------------------|---------|
| Abaixo de R$ 100.00         | R$ 20.00 |
| De R$ 100.00 até R$ 200.00  | R$ 12.00 |
| R$ 200.00 ou mais           | Grátis  |

---

## 🏗️ Estrutura do projeto

src/main/java/com/devsuperior/desafio
├── DesafioApplication.java # Classe principal
├── entities
│ └── Order.java # Entidade do pedido
├── services
│ ├── ShippingService.java # Serviço de frete
│ └── OrderService.java # Serviço de cálculo do pedido
└── controllers
└── OrderController.java # Exposição via REST
