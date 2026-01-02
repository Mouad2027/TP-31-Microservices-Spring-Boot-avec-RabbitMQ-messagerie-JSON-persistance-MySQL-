package com.goaichimouad.amqp.sender;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application AMQP Message Sender Service.
 * Cette application Spring Boot fournit des APIs REST pour publier des messages vers RabbitMQ.
 * 
 * <p>L'application utilise Spring AMQP pour la communication avec RabbitMQ et expose
 * des endpoints REST pour permettre aux clients de publier des messages dans les queues.</p>
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@SpringBootApplication
public class AmqpMessageSenderApplication {

    /**
     * Point d'entrée principal de l'application Spring Boot.
     * Initialise le contexte Spring et démarre le serveur embarqué.
     *
     * @param args arguments de ligne de commande passés au démarrage de l'application
     */
    public static void main(String[] args) {
        SpringApplication.run(AmqpMessageSenderApplication.class, args);
    }
}
