package com.goaichimouad.amqp.sender.business;

import com.goaichimouad.amqp.sender.entity.UserMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service métier pour l'envoi de messages vers RabbitMQ.
 * Gère la préparation et la publication des messages vers l'exchange configuré.
 * 
 * <p>Ce service enrichit chaque message avec des métadonnées (ID unique, timestamp)
 * avant de l'envoyer à RabbitMQ. Il utilise {@link RabbitTemplate} pour l'interaction
 * avec le broker RabbitMQ et convertit automatiquement les objets Java en JSON.</p>
 * 
 * <p>La configuration de l'exchange et de la routing key est externalisée dans
 * le fichier application.yml pour faciliter la configuration selon les environnements.</p>
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Service
public class MessageSenderService {

    private static final Logger logger = LoggerFactory.getLogger(MessageSenderService.class);

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name:user.exchange}")
    private String exchangeName;

    @Value("${rabbitmq.routing.key:user.routingkey}")
    private String routingKey;

    /**
     * Constructeur avec injection de dépendances pour RabbitTemplate.
     * RabbitTemplate est le composant central de Spring AMQP pour l'envoi de messages.
     *
     * @param rabbitTemplate le template RabbitMQ configuré pour l'envoi de messages avec conversion JSON
     */
    public MessageSenderService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Envoie un message utilisateur vers RabbitMQ avec enrichissement automatique.
     * Cette méthode effectue les opérations suivantes:
     * <ol>
     *   <li>Génère un identifiant unique (UUID) pour le message</li>
     *   <li>Ajoute un timestamp de création</li>
     *   <li>Publie le message vers l'exchange configuré avec la routing key</li>
     *   <li>Retourne le message enrichi pour confirmation</li>
     * </ol>
     * 
     * <p>Le message est automatiquement converti en JSON grâce au
     * Jackson2JsonMessageConverter configuré dans RabbitMQConfig.</p>
     * 
     * <p>En cas d'erreur de connexion à RabbitMQ, une AmqpException sera levée
     * et devra être gérée par l'appelant.</p>
     *
     * @param userMessage le message utilisateur à envoyer (userId, userName, messageContent)
     * @return le message enrichi avec messageId et timestamp après envoi réussi
     * @throws org.springframework.amqp.AmqpException en cas d'erreur de communication avec RabbitMQ
     */
    public UserMessage sendMessage(UserMessage userMessage) {
        // Enrichissement du message avec des métadonnées
        userMessage.setMessageId(UUID.randomUUID().toString());
        userMessage.setTimestamp(LocalDateTime.now());

        logger.info("Sending message to exchange '{}' with routing key '{}': {}",
                exchangeName, routingKey, userMessage);

        // Envoi du message via RabbitTemplate (conversion JSON automatique)
        rabbitTemplate.convertAndSend(exchangeName, routingKey, userMessage);

        logger.info("Message sent successfully with ID: {}", userMessage.getMessageId());

        return userMessage;
    }
}
