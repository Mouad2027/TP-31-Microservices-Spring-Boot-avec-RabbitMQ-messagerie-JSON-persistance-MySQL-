 # AMQP Message Sender

 Ce projet est une application Spring Boot pour l'envoi de messages utilisant AMQP (Advanced Message Queuing Protocol) avec RabbitMQ. Il fournit une API REST pour envoyer des messages et est conçu à des fins éducatives et de démonstration.

 ## Auteur

 **Goaichi Mouad**
 - GitHub: [@Mouad2027](https://github.com/Mouad2027)

 ## Fonctionnalités
 - Envoi de messages vers des queues RabbitMQ
 - Points de terminaison API RESTful
 - Configuration via `application.yml`
 - Support Docker Compose pour le développement local

 ## Technologies Utilisées
 - Java 17+
 - Spring Boot
 - Spring AMQP
 - RabbitMQ
 - Docker Compose

 ## Démarrage

 ### Prérequis
 - Java 17 ou supérieur
 - Maven
 - Docker & Docker Compose

 ### Compilation et Exécution

 1. **Cloner le dépôt**
    ```sh
    git clone https://github.com/Mouad2027/[nom-du-repo]
    cd [nom-du-repo]
    ```
    
 2. **Démarrer RabbitMQ avec Docker Compose**
    ```sh
    docker-compose up -d
    ```

 3. **Compiler l'application**
    ```sh
    mvn clean package
    ```

 4. **Exécuter l'application**
    ```sh
    mvn spring-boot:run
    ```

 ### Utilisation de l'API
 - **POST /api/produce**
   - Envoyer un message vers la queue.
   - Exemple de corps de requête:
     ```json
     {
       "userId": "user123",
       "userName": "John Doe",
       "messageContent": "Hello, RabbitMQ!"
     }
     ```

 - **GET /api/health**
   - Vérifier l'état de santé du service

 ## Configuration
 - Modifier `src/main/resources/application.yml` pour changer les paramètres RabbitMQ ou de l'application.

 ## Structure du Projet
 - `amqp-message-sender/` - Application principale Spring Boot
 - `docker-compose.yml` - Fichier Docker Compose pour RabbitMQ et MySQL

 ## Licence
 Ce projet est sous licence pour usage éducatif.
