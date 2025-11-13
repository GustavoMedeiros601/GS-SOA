# SafeRoute – Sistema de Roteirização e Gestão de Entregas
**Arquitetura orientada a serviços (SOA)** • **Java 17** • **Spring Boot** • **Maven Multi-Module**

---
## Aluno: Gustavo Medeiros M. da Silva - RM552093

---


##  1. Visão Geral do Projeto
O **SafeRoute** é um sistema modular para gestão, roteirização e rastreamento de entregas.  
Desenvolvido como parte da Global Solution 2025.2 da disciplina **SOA & Web Services**, o projeto aplica arquitetura orientada a serviços (SOA) utilizando **Java 17**, **Spring Boot** e **Maven Multi-Module**.

O sistema é composto por três microserviços independentes, que se comunicam via REST:

- **PedidosService** – Cadastro, consulta e roteirização de pedidos
- **RoteirizacaoService** – Simulação do cálculo de rotas
- **RastreamentoService** – Consulta e atualização do status da entrega

Cada módulo opera de maneira independente, garantindo baixo acoplamento e alta escalabilidade.

---


## 2. Benefícios da arquitetura
- Modularidade
- Reutilização de código
- Independência entre serviços
- Facilidade de manutenção
- Evolução das funcionalidades sem impacto global

---

## 3. Tecnologias Utilizadas

### Backend
- **Java 17**
- **Spring Boot (Web, JPA, Security, Validation)**
- **Maven Multi-Module**
- **Lombok**
- **JPA/Hibernate**
- **MySQL ou H2**
- **RestTemplate para comunicação entre serviços**

---

##  4. Microserviços

### 4.1 PedidosService
Funções principais:
- Criar pedidos
- Listar pedidos
- Consultar pedido por ID
- Enviar pedido para roteirização
- Atualizar status

Endpoints principais:

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST   | `/pedidos` | Cria novo pedido |
| GET    | `/pedidos` | Lista todos os pedidos |
| GET    | `/pedidos/{id}` | Consulta por ID |
| POST   | `/pedidos/{id}/roteirizar` | Solicita cálculo de rota |

---

### 4.2 RoteirizacaoService
Responsável pelo cálculo simulado das rotas com base nos dados enviados pelo PedidosService.

Retorno comum:
- Rota sugerida
- Estimativa de tempo
- Distância estimada

---

### 4.3 RastreamentoService
Gerencia o status de entrega de cada pedido, permitindo atualizações e consultas.

---

## 5. Padrões Aplicados

- **SOA (Service-Oriented Architecture)**
- **DTO Pattern**
- **Controller → Service → Repository**
- **Inversão de Controle (IoC)**
- **Camadas claras e desacopladas**
- **Comunicação REST entre serviços**

---

## 6. Como Executar

1. Entre na pasta do serviço desejado:
2. Execute com Maven:

Ou execute diretamente pela classe `Application.java` no IntelliJ.

---

## 7. SOA na Prática no SafeRoute
Este projeto ilustra SOA através de:

- Serviços independentes e fracamente acoplados
- Comunicação via HTTP/REST
- Isolamento de regras de negócio
- Evolução independente de cada módulo
- Padronização via POM pai

Esses fatores atendem completamente os requisitos da disciplina.

---

## 8. Conclusão
O SafeRoute apresenta uma estrutura modular, escalável e alinhada com os princípios de SOA, entregando:

- Arquitetura distribuída
- Múltiplos microserviços independentes
- Comunicação REST funcional
- Camadas bem definidas
- Tecnologias modernas e adequadas ao problema

O projeto fornece uma solução sólida e coerente para os requisitos da Global Solution 2025.2, mantendo clareza, organização e boas práticas de desenvolvimento.

---



