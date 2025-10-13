FROM openjdk:17-jdk-slim

WORKDIR /app

# Instalar dependências para ML
RUN apt-get update && apt-get install -y \
    maven \
    python3 \
    python3-pip \
    && rm -rf /var/lib/apt/lists/*

# Copiar arquivos de dependências
COPY pom.xml .
COPY shared/pom.xml shared/

# Baixar dependências
RUN mvn dependency:go-offline -B

# Copiar código fonte
COPY shared/src shared/src
COPY ai-service/src ai-service/src
COPY ai-service/pom.xml ai-service/

# Build da aplicação
RUN mvn clean package -DskipTests

# Expor porta
EXPOSE 8085

# Comando para executar
CMD ["java", "-jar", "ai-service/target/ai-service-1.0.0.jar"]
