1. What makes an API “RESTful”? How does our implementation adhere to REST principles?

Une API RESTful suit les règles de REST.

Chaque ressource a son URL (ex : /api/students/{id})

On utilise les bonnes méthodes HTTP :

GET pour lire

POST pour créer

PUT pour mettre à jour

DELETE pour supprimer

Les données sont envoyées et reçues en JSON

L’API ne garde pas d’état (stateless)

2. Why did we use separate layers (controller, service, repository) instead of putting all logic in the controller?

Controller : reçoit les requêtes et renvoie la réponse

Service : contient la logique métier

Repository : gère la base de données

Avantages :

Code plus organisé et facile à maintenir

Service peut être réutilisé dans plusieurs controllers

Plus simple pour tester

3. How does Spring Boot simplify the creation of a REST API compared to traditional Java web applications?

Auto-configuration → moins de configuration manuelle

Serveur intégré → on peut lancer directement sans Tomcat externe

Annotations → @RestController, @GetMapping, etc. simplifient le code

Spring Data JPA → CRUD automatique

Gestion des exceptions et validation déjà intégrée

4. What would you need to change to make this application use a production database like MySQL or PostgreSQL?

Ajouter la dépendance MySQL/PostgreSQL dans pom.xml

Modifier application.properties avec l’URL, le user et le mot de passe

Créer la base de données dans MySQL/PostgreSQL avant de lancer l’application

5. How would you implement authentication and authorization for this API?

Ajouter Spring Security

Définir des utilisateurs et des rôles (ex : ADMIN, USER)

Utiliser JWT → on reçoit un token après le login et chaque requête vérifie ce token

Protéger les endpoints selon le rôle, ex : @PreAuthorize("hasRole('ADMIN')")