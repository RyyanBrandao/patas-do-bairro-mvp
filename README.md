# Clínica Veterinária Popular Patas do Bairro — MVP

Sistema web responsivo (Mobile-First) desenvolvido como Produto Mínimo Viável (MVP) para a disciplina de **Projeto de Software** (Análise e Desenvolvimento de Sistemas), voltado à digitalização da rotina operacional da **Clínica Veterinária Popular Patas do Bairro** e alinhado ao **ODS 3 (Saúde e Bem-Estar)**.

## Objetivo do MVP
Eliminar os gargalos operacionais do controle manual em papel e WhatsApp, unificando em uma única plataforma leve e gratuita:
* **Agenda Diária (RF-01 / RF-04):** Busca rápida por telefone do tutor, controle de horários sem sobreposição e atualização ágil de status (`Agendado`, `Confirmado`, `Atendido`, `Faltou`).
* **Prontuário Clínico Simplificado (RF-03):** Registro permanente de atendimentos, alertas visuais de alergias, peso, diagnóstico e prescrição vinculados ao pet.
* **Controle de Estoque e Indicadores (RF-02):** Baixa automática e atômica de vacinas/insumos vinculada ao atendimento, com alertas visuais de estoque mínimo e painel de indicadores mensais.

## Arquitetura e Tecnologias
O projeto segue a **Arquitetura Monolítica em Camadas (MVC)**:
* **Linguagem e Framework:** Java 21 LTS + Spring Boot 4.2.0
* **Interface (View):** Thymeleaf + Bootstrap 5 (HTML5/CSS3 responsivo)
* **Persistência (Model):** Spring Data JPA + SQLite (arquivo local `clinica.db`)
* **Segurança:** Spring Security (autenticação com hash BCrypt, controle de acesso e proteção CSRF)
* **Qualidade e CI:** JUnit 5, Mockito, JaCoCo e GitHub Actions

## Como executar localmente
1. Certifique-se de ter o **Java 21 (OpenJDK)** instalado.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/RyyanBrandao/patas-do-bairro-mvp.git](https://github.com/RyyanBrandao/patas-do-bairro-mvp.git)
   cd patas-do-bairro-mvp

   Execute a aplicação via Maven Wrapper:
   /mvnw spring-boot:run (no Windows, usa-se mvnw.cmd spring-boot:run)
   Acesse no navegador: http://localhost:8080