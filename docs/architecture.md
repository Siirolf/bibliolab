# Architecture BiblioLab
 
```mermaid
flowchart LR
    subgraph API["API Spring Boot (backend)"]
        C["BookController<br/>HTTP"] --> S["BookService<br/>règles métier"]
        S --> R["BookRepository<br/>accès aux données"]
    end
    U["Navigateur"] --> V["Vue 3 + Vuetify<br/>(bibliolab-frontend)"]
    V -- "HTTP + JSON<br/>GET /api/books" --> C
    R -- "JPA / Hibernate" --> DB[("PostgreSQL<br/>author · theme · book")]
```
 
| Élément | Responsabilité |
|---|---|
| Vue 3 + Vuetify | Affiche le catalogue et gère les états : chargement, erreur, liste vide |
| Controller | Reçoit la requête HTTP et renvoie la réponse |
| Service | Porte les règles métier et prépare les données |
| Repository | Accède aux données via JPA / Hibernate |
| PostgreSQL | Stocke les auteurs, les thèmes et les livres |
 
Le navigateur ne se connecte jamais directement à PostgreSQL : le contrat JSON de l'API fait le lien.
 
## Wireframe
 
![Wireframe du catalogue](wireframe.png)