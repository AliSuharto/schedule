#FROM ubuntu:latest
#LABEL authors="Ali Suharto"
## 1. Utiliser l'image officielle de PostgreSQL comme base
#FROM postgres:15
#
## 2. Définir les variables d'environnement pour l'initialisation
#ENV POSTGRES_USER=mon_utilisateur
#ENV POSTGRES_PASSWORD=mon_mot_de_passe_secret
#ENV POSTGRES_DB=ma_base_de_donnees
#
## 3. (Optionnel) Copier un script de configuration ou d'initialisation
## Créez un fichier 'init.sql' dans le même répertoire que votre Dockerfile
#COPY init.sql /docker-entrypoint-initdb.d/
#
## 4. Exposer le port par défaut de PostgreSQL
#EXPOSE 5432
#
## 5. Utiliser un volume pour persister les données (géré au lancement)
## VOLUME /var/lib/postgresql/data
#
#ENTRYPOINT ["top", "-b"]