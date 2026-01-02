package com.goaichimouad.amqp.sender.configuration;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuration RabbitMQ pour le service AMQP Message Sender.
 * Configure l'infrastructure de messagerie: exchanges, queues, bindings et convertisseurs.
 * 
 * <p>Cette configuration définit l'architecture de messagerie suivante:</p>
 * <ul>
 *   <li>Un Direct Exchange pour router les messages selon une routing key exacte</li>
 *   <li>Une queue durable pour persister les messages</li>
 *   <li>Un binding entre l'exchange et la queue avec une routing key</li>
 *   <li>Un convertisseur JSON pour la sérialisation/désérialisation automatique</li>
 * </ul>
 * 
 * <p>Les paramètres (noms d'exchange, queue, routing key) sont externalisés dans
 * application.yml pour permettre une configuration flexible selon les environnements.</p>
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Configuration
public class RabbitMQConfig {

    /**
     * Name of the exchange for user messages.
     */
    @Value("${rabbitmq.exchange.name:user.exchange}")
    private String exchangeName;

    /**
     * Name of the queue for user messages.
     */
    @Value("${rabbitmq.queue.name:user.queue}")
    private String queueName;

    /**
     * Routing key for user messages.
     */
    @Value("${rabbitmq.routing.key:user.routingkey}")
    private String routingKey;

    /**
     * Crée un Direct Exchange pour router les messages utilisateur.
     * Un Direct Exchange route les messages vers les queues dont la binding key
     * correspond exactement à la routing key du message.
     * 
     * <p>L'exchange est créé de manière durable, ce qui signifie qu'il survivra
     * à un redémarrage du broker RabbitMQ.</p>
     *
     * @return instance de DirectExchange configurée avec le nom depuis application.yml
     */
    @Bean
    public DirectExchange userExchange() {
        return new DirectExchange(exchangeName);
    }

    /**
     * Crée une queue durable pour les messages utilisateur.
     * Une queue durable persiste sur le disque et survivra à un redémarrage de RabbitMQ.
     * Les messages dans cette queue sont également persistés pour éviter leur perte.
     * 
     * <p>La queue est construite avec QueueBuilder.durable() pour garantir
     * la durabilité des messages même en cas de crash du broker.</p>
     *
     * @return instance de Queue configurée comme durable
     */
    @Bean
    public Queue userQueue() {
        return QueueBuilder.durable(queueName).build();
    }

    /**
     * Crée un binding (liaison) entre la queue et l'exchange avec une routing key.
     * Le binding définit la règle de routage: tous les messages publiés sur l'exchange
     * avec cette routing key seront routés vers cette queue.
     * 
     * <p>Spring AMQP gère automatiquement la déclaration du binding au démarrage
     * de l'application, assurant que l'infrastructure est correctement configurée.</p>
     *
     * @param userQueue la queue à lier (injectée automatiquement par Spring)
     * @param userExchange l'exchange auquel lier la queue (injecté automatiquement)
     * @return instance de Binding configurée avec la routing key
     */
    @Bean
    public Binding userBinding(Queue userQueue, DirectExchange userExchange) {
        return BindingBuilder.bind(userQueue).to(userExchange).with(routingKey);
    }

    /**
     * Crée un convertisseur de messages Jackson JSON pour la sérialisation.
     * Ce convertisseur transforme automatiquement les objets Java en JSON lors de l'envoi
     * et désérialise le JSON en objets Java lors de la réception.
     * 
     * <p>Jackson2JsonMessageConverter utilise la bibliothèque Jackson pour gérer
     * la conversion, supportant tous les types de données Java courants et les annotations
     * Jackson pour une personnalisation avancée.</p>
     *
     * @return instance de MessageConverter utilisant Jackson pour la conversion JSON
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Crée et configure un RabbitTemplate avec la conversion JSON.
     * RabbitTemplate est le composant central de Spring AMQP pour envoyer et recevoir
     * des messages. Il encapsule la logique de connexion et de communication avec RabbitMQ.
     * 
     * <p>Le template est configuré avec le convertisseur JSON pour permettre
     * l'envoi automatique d'objets Java convertis en JSON. Cela simplifie grandement
     * le code applicatif en évitant la conversion manuelle.</p>
     *
     * @param connectionFactory la factory de connexion RabbitMQ (injectée automatiquement
     *                         par Spring Boot avec les propriétés de application.yml)
     * @return instance de RabbitTemplate configurée avec conversion JSON
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}
