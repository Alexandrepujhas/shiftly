FROM openjdk:17-jdk-slim

WORKDIR /app

# Instalar dependências do OpenCV
RUN apt-get update && apt-get install -y \
    maven \
    libopencv-dev \
    python3-opencv \
    && rm -rf /var/lib/apt/lists/*

# Copiar arquivos de dependências
COPY pom.xml .
COPY shared/pom.xml shared/

# Baixar dependências
RUN mvn dependency:go-offline -B

# Copiar código fonte
COPY shared/src shared/src
COPY facial-recognition-service/src facial-recognition-service/src
COPY facial-recognition-service/pom.xml facial-recognition-service/

# Build da aplicação
RUN mvn clean package -DskipTests

# Expor porta
EXPOSE 8083

# Comando para executar
CMD ["java", "-jar", "facial-recognition-service/target/facial-recognition-service-1.0.0.jar"]
