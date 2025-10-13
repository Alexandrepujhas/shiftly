FROM openjdk:17-jdk-slim

WORKDIR /app

# Copiar arquivos de dependências
COPY pom.xml .
COPY shared/pom.xml shared/

# Baixar dependências
RUN apt-get update && apt-get install -y maven
RUN mvn dependency:go-offline -B

# Copiar código fonte
COPY shared/src shared/src
COPY auth-service/src auth-service/src
COPY auth-service/pom.xml auth-service/

# Build da aplicação
RUN mvn clean package -DskipTests

# Expor porta
EXPOSE 8081

# Comando para executar
CMD ["java", "-jar", "auth-service/target/auth-service-1.0.0.jar"]
