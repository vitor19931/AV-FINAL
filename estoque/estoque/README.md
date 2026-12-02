# Controle de Estoque (entrega parcial)

Spring Boot 4.0.10, Java 17 e MySQL. Entrega parcial: cadastro de usuários e login.

## Como executar
1. Inicie o MySQL na porta 3306.
2. Em `src/main/resources/application.properties`, ajuste `spring.datasource.username` e `spring.datasource.password`. O banco `estoque_senai` é criado automaticamente.
3. Execute `mvnw spring-boot:run` (Windows) ou `./mvnw spring-boot:run`, ou rode `EstoqueApplication` pela IDE.
4. Acesse http://localhost:8080, clique em Cadastre-se e crie o primeiro usuário.

O script `banco/script_estoque_senai.sql` contém o modelo físico do banco.
