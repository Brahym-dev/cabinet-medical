
# Étape 1 : Construction de l'application
FROM maven:3.9.9-eclipse-temurin-21 AS build

# Répertoire de travail
WORKDIR /app

# Copier le fichier pom.xml
COPY pom.xml .

# Copier le code source
COPY src ./src

# Construire le projet
RUN mvn clean package -DskipTests

# Étape 2 : Exécution de l'application
FROM eclipse-temurin:21-jre

# Répertoire de travail
WORKDIR /app

# Copier le fichier JAR généré
COPY --from=build /app/target/*.jar app.jar

# Exposer le port Spring Boot
EXPOSE 8080

# Lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]