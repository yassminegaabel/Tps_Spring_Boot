## 3. What is the significance of the'@SpringBootApplication'annotation?

Combine '@Configuration, @EnableAutoConfiguration et @ComponentScan'.

Sans elle, l’application ne démarre pas correctement.

## 4. How would you change the port number in a Spring Boot application?
 Dans le fichier src/main/resources/application.properties on ajoute la ligne "server.port=8080".

## 5. What are the advantages of using Spring Boot compared to traditional Java web applications?
Démarrage rapide des applications.
Auto-configuration.
Standalone Applications.
Embedded Servers.
Production-ready Features.
Spring Boot Starters.
minimal configuration.

## 1.What annotations did you use in this lab, and what is the purpose of each?

`@SpringBootApplication`
  - Placée sur la classe principale.  
  - Sert à définir que c’est une application Spring Boot.  
  - Combine trois choses : `@Configuration` (classe de configuration), `@EnableAutoConfiguration` (configuration automatique) et `@ComponentScan` (cherche automatiquement les autres classes et composants).

- `@RestController`
  - Placée sur la classe du controller.  
  - Permet de retourner directement des données JSON au lieu de pages HTML.

- `@GetMapping("/api/greeting")`
  - Lie la méthode aux requêtes HTTP GET sur le chemin `/api/greeting`.

- `@RequestParam`
  - Lie les paramètres de l’URL (query string) aux variables de la méthode.  
  - Exemple : `?name=Yasmina` → variable `name` dans la méthode.

---

## 2. How does Spring Boot convert Java objects to JSON?

- Spring Boot utilise automatiquement **Jackson**.  
- Quand on retourne un objet Java (ex : `Greeting`), Spring Boot le convertit automatiquement en JSON.  
- Exemple :
```java
return new Greeting(1, "Hello, Yasmina!");

