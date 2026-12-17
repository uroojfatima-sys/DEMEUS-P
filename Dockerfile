
# Build and test DEMEUS using Java 17
FROM maven:3.9.9-eclipse-temurin-17

WORKDIR /workspace

COPY pom.xml .
COPY config ./config
COPY src ./src
COPY data ./data

# Compile, run tests and verify project quality
RUN mvn --batch-mode clean verify -DskipTests=false

# Display successful verification message
CMD ["sh", "-c", "echo 'DEMEUS Docker verification completed successfully.'"]
