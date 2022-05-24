# SISTEMAS BJA - MINSALUD.

Unidad de Sistemas [BJA](https://bja.com.bo)

Nucleo de Sistemas con Autenticacion SSO del Bono Juana Azurduy (Angular - Spring Boot - Postgresql)

## Instalacion

Primeramente debe instalar en su entorno de Desarrollo lo siguiente: 

```bash
# Postgresql
https://www.postgresql.org/download/
# Java 11
https://openjdk.java.net/projects/jdk/11/
# Maven
https://maven.apache.org/download.cgi
# Lombok
https://projectlombok.org/
# Node LTS 14
https://nodejs.org/es/
# Angular CLI (ejecutar en consola)
npm install -g @angular/cli
```
## Entornos de Desarrollo Recomendados 

Spring Tools Suite [STS](https://spring.io/tools)

Visual Studio Code [VSC](https://code.visualstudio.com/)

DBeaver  [DB](https://dbeaver.io/)

## Comandos de Ejecucion Angular
Dato a tener en cuenta: 

El presente Nucleo de Sistemas Maneja un Grupo de perfiles de Desarrollo tanto para ejecucion y despliegue en el servidor por lo cual para su manejo se debe tomar en cuenta la utilizacion de los siguientes comandos

```javascript
# Las configuraciones de los distintos perfiles se encuentra en los archivos de la carpeta: 'Environmets'
# De manera predifinida la Aplicacion se ejecutara con el perfil 'dev': 

# Comando de Ejecucion:
  ng serve

# Comando de Ejecucion con otro Perfil:
  ng serve --configuration=prod

# Comando de Compilacion con un Perfil:
  ng build --configuration=prod
```

## Comandos de Ejecucion Spring Boot

```java
# Las configuraciones de los distintos perfiles se encuentra en el los archivos de la carpeta: 'Resources'
# Activar el perfil a Utilizar en el archivo Principal de la aplicacion antes de compilar el proyecto,
  el cual tiene la anotacion: '@SpringBootApplication'

# De manera predifinida la configuracion de la Aplicacion se ejecutara con el perfil 'dev' el cual esta descomentado: 
  springApp.setAdditionalProfiles("dev");
  //springApp.setAdditionalProfiles("pre");
  //springApp.setAdditionalProfiles("prod");

# Comando de Ejecucion Spring-Boot:
  mvn sprig-boot:run

# Ahora bien tambien se da el caso que todo este comentado, en ese caso para correr el programa debe añadir el comando
 -D para cargar el perfil con el cual trabajara en desarrollo:
# Comando de Ejecucion Spring-Boot con perfiles en modo desarrollo:
  mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Comando de Ejecucion Maven:
  mvn clean install

# Comando para compilar a produccion el archivo 'app.jar'
  java -jar file.jar --spring.profiles.active=production
```

## Desarrolladores
Alejandro Lima Maldonado

Ernesto Miranda Choqueticlla

Deybes Richart Condori

## License
[COMPILER DREAMS](https://choosealicense.com/licenses/mit/)