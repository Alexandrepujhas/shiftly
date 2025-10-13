FROM openjdk:17-jdk-slim

WORKDIR /app

# Copiar arquivos de dependências
COPY pom.xml .
COPY config-service/pom.xml config-service/

# Baixar dependências
RUN apt-get update && apt-get install -y maven
RUN mvn dependency:go-offline -B

# Copiar código fonte
COPY config-service/src config-service/src

# Build da aplicação
RUN mvn clean package -DskipTests

# Expor porta
EXPOSE 8888

# Comando para executar
CMD ["java", "-jar", "config-service/target/config-service-1.0.0.jar"]
