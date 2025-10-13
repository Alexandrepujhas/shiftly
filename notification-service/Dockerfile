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
COPY notification-service/src notification-service/src
COPY notification-service/pom.xml notification-service/

# Build da aplicação
RUN mvn clean package -DskipTests

# Expor porta
EXPOSE 8087

# Comando para executar
CMD ["java", "-jar", "notification-service/target/notification-service-1.0.0.jar"]
