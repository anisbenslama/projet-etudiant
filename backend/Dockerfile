# Étape 1: Construction de l'application avec Maven
FROM maven:3.9.5-eclipse-temurin-17 AS build

# Définir l'encodage
ENV LANG=en_US.UTF-8
ENV LANGUAGE=en_US:en
ENV LC_ALL=en_US.UTF-8

# Définir le répertoire de travail
WORKDIR /app

# Copier le fichier pom.xml
COPY pom.xml .

# Télécharger les dépendances
RUN mvn dependency:go-offline

# Copier le code source
COPY src ./src

# Compiler et empaqueter l'application
RUN mvn clean package -DskipTests -Dproject.build.sourceEncoding=UTF-8

# Étape 2: Exécution de l'application
FROM eclipse-temurin:17-jre-alpine

# Définir l'encodage
ENV LANG=en_US.UTF-8
ENV LANGUAGE=en_US:en
ENV LC_ALL=en_US.UTF-8

# Définir le répertoire de travail
WORKDIR /app

# Copier le JAR depuis l'étape de build
COPY --from=build /app/target/*.jar app.jar

# Exposer le port 8080
EXPOSE 8080

# Variable d'environnement pour le profil actif
ENV SPRING_PROFILES_ACTIVE=docker

# Commande pour lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]
