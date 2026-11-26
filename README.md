# eDoctorat

eDoctorat est un projet de portail de gestion des candidatures au doctorat. Le
dépôt contient le modèle de données Java et JPA du projet ainsi que la mise en
œuvre de l’atelier Spring Security. La plateforme complète de dépôt et
d’examen des candidatures reste à développer.

## Lancer avec Docker Compose

Prérequis : Docker Desktop avec le moteur démarré. Dans le dossier du projet,
copier le fichier d’exemple et définir des mots de passe locaux dans le fichier
`.env`.

```powershell
Copy-Item .env.example .env
```

`DB_PASSWORD` et `MYSQL_ROOT_PASSWORD` sont nécessaires pour une nouvelle base
MySQL. Définir `SECURITY_PASSWORD` et `SECURITY_ADMIN_PASSWORD` pour créer les
comptes de test `user` et `admin`, avec des mots de passe distincts. Spring
insère ces comptes à leur première création. Changer ensuite une variable
ne modifie pas un compte déjà présent. De même, les variables MySQL
d’initialisation s’appliquent à la première création du volume.

```powershell
docker compose up -d --build
```

Ouvrir [eDoctorat](http://localhost:8082/). Compose lance les services
`db` (MySQL, schéma `edoctorat_docker`) et `app` (Spring Boot). Il attend
que MySQL soit prêt avant de lancer l’application.

## Vérifier la sécurité

- `/` et `/home` sont accessibles sans compte.
- `/hello` exige une connexion et affiche le nom de l’utilisateur. Pour les comptes MySQL, la page affiche aussi le message enregistré en base.
- `/admin` est réservé au rôle `ADMIN`. Le compte `user` reçoit une réponse `403`.
- `/logout` affiche une confirmation de déconnexion.

Les comptes locaux réutilisent les tables `auth_user`, `auth_group` et
`auth_user_groups`. Les comptes de démonstration utilisent des mots de passe
hachés avec BCrypt.

### Activer la connexion Google

Dans [Google Auth Platform](https://console.cloud.google.com/auth/clients),
créer un client OAuth de type **Application Web**. Enregistrer l’URI de
redirection correspondant au mode de lancement.

- Docker Compose : `http://localhost:8082/login/oauth2/code/google`
- IntelliJ en HTTP : `http://localhost:8081/login/oauth2/code/google`
- IntelliJ en HTTPS : `https://localhost:8443/login/oauth2/code/google`

Pour Docker, créer `.env.google.local` à la racine du projet avec ces variables,
puis relancer `docker compose up -d`.

```dotenv
SPRING_PROFILES_ACTIVE=google
GOOGLE_CLIENT_ID=
GOOGLE_CLIENT_SECRET=
```

Si le projet Google exige des utilisateurs de test, ajouter le compte de la
démonstration dans **Audience**. La page `/login` affiche **Connexion avec Google**
quand le profil `google` est actif. Une session Google permet d’accéder à
`/hello`. Le rôle `ADMIN` n’est pas attribué par Google.

Les fichiers `.env`, `.env.google.local` et le certificat de démonstration
restent locaux. Utiliser un secret OAuth propre à son client Google.

## Lancer dans IntelliJ

Ouvrir le `pom.xml` comme projet Maven avec un JDK 17 ou supérieur. Créer le
schéma `edoctorat_test` dans une instance MySQL locale sur le port `3306`.
Fournir `DB_USER` et `DB_PASSWORD` dans la configuration Spring Boot ou dans
`.env`, puis lancer `EDoctoratApplication`. L’application écoute sur
[localhost:8081](http://localhost:8081/).

Pour Google, définir `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET` et
`SPRING_PROFILES_ACTIVE=google` dans la configuration de lancement.

### Démonstration HTTPS

Créer un certificat de développement à la racine du projet avec le `keytool`
du JDK.

```powershell
keytool -genkeypair -alias edoctorat -keyalg RSA -storetype PKCS12 -keystore edoctorat-local.p12 -dname "CN=localhost" -ext "SAN=dns:localhost"
```

Dans IntelliJ, définir `SSL_KEY_STORE_PASSWORD` avec le mot de passe du
certificat et activer le profil `https`. La requête vers
`http://localhost:8081/home` redirige vers `https://localhost:8443/home`.
Pour activer Google avec HTTPS, utiliser `SPRING_PROFILES_ACTIVE=https,google`.

## Binôme

- [Zaynab Sqalli Adoui](https://github.com/Sqalli-AdouiZaynab)
- [Meryem Janfour](https://github.com/JanfourMeryem)
