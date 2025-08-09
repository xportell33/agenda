# Utilitzem una imatge base de Java 8
FROM openjdk:8-jdk-alpine

# Defineix el directori de treball dins del contenidor
WORKDIR /app

# Copia el fitxer .war a l'interior del contenidor
# Assegura't de reemplaçar "el-teu-arxiu.war" pel nom real del teu fitxer
COPY target/xavi.war /app/xavi.war

# Exposa el port que utilitza l'aplicació (per defecte, Tomcat sol ser el 8080)
EXPOSE 8080

# Comandament per executar el fitxer .war
CMD ["java", "-jar", "xavi.war"]
