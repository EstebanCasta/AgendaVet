# Imagen base con Java 21 para ejecutar la aplicación.
FROM eclipse-temurin:21-jre

# Carpeta de trabajo dentro del contenedor.
WORKDIR /app

# Copia el JAR construido por Maven a la imagen.
COPY target/agenda-vet-api-0.0.1-SNAPSHOT.jar app.jar

# Documenta el puerto que utiliza Spring Boot.
EXPOSE 8080

# Comando que se ejecuta cuando inicia el contenedor.
ENTRYPOINT ["java", "-jar", "app.jar"]
