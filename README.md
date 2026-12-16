# BiblioLab

Catalogue de livres : chaque livre a un titre, une année de publication, un auteur et un thème.
Chaîne complète : Vue 3 + Vuetify → API REST Spring Boot → PostgreSQL.

## Technologies
- Frontend : Vue 3, Vuetify, Vite (Node 24)
- Backend : Java 25, Spring Boot, Maven Wrapper, Spring Data JPA
- Base de données : PostgreSQL
- Gestion de projet : Jira (projet LIB), Git et GitHub

## Organisation du dépôt
```
backend/              API Spring Boot
bibliolab-frontend/   application Vue + Vuetify
database/             scripts SQL
docs/                 wireframe et schéma d'architecture
```

## Lancer le projet (Windows)
1. **Base** : créer la base `bibliolab` dans pgAdmin, puis exécuter `database/01-create-and-seed.sql`.
2. **Backend** :
   ```
   cd backend
   mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
   ```
   Vérification : http://localhost:8080/api/books
3. **Frontend** :
   ```
   cd bibliolab-frontend
   npm install
   npm run dev
   ```

## Règles de l'équipe
- `main` : versions livrées. `develop` : intégration. Une branche courte par ticket, créée depuis `develop` (`feat/LIB-4-list-books`).
- Commits : `type(LIB-x): description` (Conventional Commits).
- Jamais de push direct sur `main` ni `develop` : Pull Request et au moins une relecture.