package com.goaichimouad.amqp.sender.api;

import com.goaichimouad.amqp.sender.business.MessageSenderService;
import com.goaichimouad.amqp.sender.entity.UserMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la gestion des requêtes d'envoi de messages.
 * Expose des endpoints pour publier des messages vers RabbitMQ via le protocole AMQP.
 * 
 * <p>Ce contrôleur agit comme point d'entrée de l'API REST et délègue la logique métier
 * au service {@link MessageSenderService}. Il gère les requêtes HTTP et retourne
 * les réponses appropriées avec les codes de statut HTTP correspondants.</p>
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@RestController
@RequestMapping("/api")
public class MessageController {

    private static final Logger logger = LoggerFactory.getLogger(MessageController.class);

    private final MessageSenderService messageSenderService;

    /**
     * Constructeur avec injection de dépendances pour MessageSenderService.
     * Utilise l'injection par constructeur recommandée par Spring pour garantir
     * l'immutabilité et faciliter les tests unitaires.
     *
     * @param messageSenderService le service responsable de l'envoi des messages vers RabbitMQ
     */
    public MessageController(MessageSenderService messageSenderService) {
        this.messageSenderService = messageSenderService;
    }

    /**
     * Endpoint REST pour publier un message utilisateur vers RabbitMQ.
     * Accepte une requête POST avec un corps JSON contenant les détails du message.
     * Le message est enrichi avec un ID unique et un timestamp avant l'envoi.
     * 
     * <p>Exemple de requête:</p>
     * <pre>
     * POST /api/produce
     * Content-Type: application/json
     * {
     *   "userId": "user123",
     *   "userName": "John Doe",
     *   "messageContent": "Hello RabbitMQ!"
     * }
     * </pre>
     *
     * @param userMessage l'objet message à publier contenant les informations de l'utilisateur et le contenu
     * @return ResponseEntity contenant le message envoyé avec les métadonnées ajoutées (ID, timestamp)
     *         et un code HTTP 201 (CREATED) en cas de succès
     */
    @PostMapping("/produce")
    public ResponseEntity<UserMessage> produceMessage(@RequestBody UserMessage userMessage) {
        logger.info("Received request to produce message for user: {}", userMessage.getUserName());

        UserMessage sentMessage = messageSenderService.sendMessage(userMessage);

        return new ResponseEntity<>(sentMessage, HttpStatus.CREATED);
    }

    /**
     * Endpoint de vérification de santé (health check) du service.
     * Permet de vérifier que l'application est démarrée et répond correctement.
     * Utilisé typiquement par les orchestrateurs (Kubernetes, Docker Swarm) ou
     * les systèmes de monitoring pour surveiller l'état du service.
     *
     * @return ResponseEntity avec un message de statut et un code HTTP 200 (OK)
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("AMQP Message Sender Service is running");
    }
}
