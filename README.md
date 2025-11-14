# Spring_Data_REST

Petit projet d'exemple Spring Boot avec Spring Data JPA et Spring Data REST.

## Description
Ce projet expose des entités `Client` et `Compte` via Spring Data REST. Il utilise une base en mémoire H2 pour le développement.

Technologies principales :
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring Data REST
- H2 (runtime)
- Lombok (optionnel)

## Prérequis
- JDK 17 installé
- Maven (si vous n'utilisez pas le wrapper) ou utilisez le wrapper fourni (`mvnw.cmd` sous Windows)

Vérifiez la version de Java :

```cmd
java -version
```

## Compiler et lancer
Depuis la racine du projet (Windows cmd) :

```cmd
mvn -DskipTests package
rem ou si vous préférez utiliser le wrapper fourni
mvnw.cmd -DskipTests package
```

Pour lancer l'application :

```cmd
mvn spring-boot:run
rem ou
java -jar target\SpringDataREST-0.0.1-SNAPSHOT.jar
```

L'application écoute par défaut sur http://localhost:8080.

Exemples de points d'accès exposés par Spring Data REST :
- GET http://localhost:8080/clients
- GET http://localhost:8080/comptes

## Problèmes courants et résolution
Problème récurrent rencontré lors de la compilation :

Erreur Maven lors de la phase `resources` :

```
MalformedInputException: Input length = 1
```

Cause probable : encodage incorrect d'un fichier dans `src/main/resources` (par ex. `application.properties`) combiné avec l'utilisation du filtrage de ressources de Maven.

Solutions recommandées (déjà appliquées dans ce projet) :
1. Désactiver le filtrage des ressources pour copier les fichiers tels quels (évite les problèmes d'encodage). Dans `pom.xml`, on peut avoir :

```xml
<resources>
  <resource>
    <directory>src/main/resources</directory>
    <filtering>false</filtering>
  </resource>
</resources>
```

2. S'assurer que les fichiers de `src/main/resources` sont encodés en UTF-8. Dans votre éditeur (IDE), re-sauvegardez `application.properties` en UTF-8.

3. Forcer l'encodage utilisé par le plugin de ressources Maven :

```xml
<plugin>
  <groupId>org.apache.maven.plugins</groupId>
  <artifactId>maven-resources-plugin</artifactId>
  <configuration>
    <encoding>UTF-8</encoding>
  </configuration>
</plugin>
```

Si l'erreur apparaît toujours :
- Ouvrez `src/main/resources/application.properties` et vérifiez qu'il ne contient pas de caractères binaires ou d'encodage inhabituel.
- Ré-enregistrez le fichier en UTF-8 avec votre IDE (IntelliJ -> File -> File Properties -> File Encoding).

## Tests
Exécuter les tests unitaires :

```cmd
mvn test
```

## Remarques
- Le `pom.xml` de ce projet contient déjà des propriétés `UTF-8` et une configuration pour copier les ressources sans filtrage afin d'éviter l'erreur `MalformedInputException`.
- Si vous avez encore des problèmes, copiez ici le contenu complet de `src/main/resources/application.properties` pour inspection.

---

