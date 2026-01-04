# PollsByClaude

Application Java (Servlets + JSP) pour créer et voter sur des sondages à choix multiples.

## Fonctionnalités (exigées)
- Créer un sondage avec une question et 3-4 options
- Afficher tous les sondages
- Voter sur un sondage
- Afficher les résultats (nombre de votes par option)
- Supprimer un sondage

## Technologies obligatoires
- Servlets Java pour traiter les requêtes
- JSP pour les pages web
- HTML/CSS pour l'interface
- Apache Tomcat comme serveur d'applications (le projet est packagé en WAR)
- Stockage en mémoire (`PollRepository` avec `HashMap` / `ArrayList`) — **pas** de base de données

## Structure du projet (à zipper / envoyer sur GitHub)
```
pollsbyclaude/
  README.md
  pom.xml
  Dockerfile
  src/
    main/
      java/
      resources/
      webapp/
        WEB-INF/
          web.xml
          views/*.jsp
        static/styles.css
```

## Build & exécution locale (prérequis : Java 11, Maven)
1. Construire le WAR :
```bash
mvn clean package
```
2. Le WAR sera généré dans `target/pollsbyclaude.war`.
3. Déployer sur Tomcat local : copiez le WAR dans le dossier `webapps/` de Tomcat et démarrez Tomcat.

## Déploiement sur Render (ou autre plateforme via Docker)
Ce repo contient un `Dockerfile` qui utilise l'image officielle Tomcat.
1. Construire l'image Docker localement :
```bash
docker build -t pollsbyclaude:latest .
```
2. Lancer :
```bash
docker run -p 8080:8080 pollsbyclaude:latest
```
3. Accédez à `http://localhost:8080/pollsbyclaude/` ou `http://localhost:8080/polls` selon le contexte.

### Déploiement sur Render via GitHub
1. Pushez ce projet sur GitHub.
2. Créez un service Web sur Render, liez le repository.
3. Choisissez "Docker" (Render utilisera le Dockerfile), Render build et déploie automatiquement.

## Livrables (conformes aux images fournies)
- Code source complet (ce repo)
- README.txt (instructions d'installation) — ceci
- Présentation PowerPoint (template fourni dans `presentation_template.txt`)
- Instructions pour la vidéo de démonstration (voir `VIDEO_INSTRUCTIONS.txt`)
- Structure `README_GROUPE.txt` fournie

## Améliorations bonus possibles (optionnel)
- Design CSS moderne / responsive
- Validation front-end des formulaires
- Messages de confirmation
- Recherche avancée
- Fonctionnalité supplémentaire (édition de sondage, authentification, export CSV)

## Notes
- Le stockage est en mémoire: redémarrer l'application réinitialise les sondages.
- Le code est commenté de façon minimale pour un rendu de projet scolaire.
