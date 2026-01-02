package com.goaichimouad.amqp.sender.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Classe entité représentant un message utilisateur à envoyer via AMQP.
 * Contient l'identification de l'utilisateur, le contenu du message et les métadonnées.
 * 
 * <p>Cette classe utilise Lombok pour générer automatiquement:</p>
 * <ul>
 *   <li>@Data: getters, setters, toString, equals et hashCode</li>
 *   <li>@Builder: pattern Builder pour une construction fluide des objets</li>
 *   <li>@NoArgsConstructor: constructeur sans arguments (requis pour Jackson)</li>
 *   <li>@AllArgsConstructor: constructeur avec tous les arguments (requis pour @Builder)</li>
 * </ul>
 * 
 * <p>La classe implémente Serializable pour permettre la sérialisation Java standard
 * si nécessaire, bien que la conversion JSON soit privilégiée pour RabbitMQ.</p>
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserMessage implements Serializable {

    /**
     * Numéro de version pour la sérialisation Java.
     * Utilisé pour garantir la compatibilité lors de la désérialisation.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Identifiant unique de l'utilisateur émetteur du message.
     * Permet de tracer l'origine du message dans le système.
     */
    private String userId;

    /**
     * Nom de l'utilisateur envoyant le message.
     * Utilisé pour l'affichage et l'identification humaine.
     */
    private String userName;

    /**
     * Contenu textuel du message.
     * Représente le corps principal du message à transmettre.
     */
    private String messageContent;

    /**
     * Horodatage de création du message.
     * Généré automatiquement par le service lors de l'envoi.
     * Utilise LocalDateTime pour un format indépendant du fuseau horaire.
     */
    private LocalDateTime timestamp;

    /**
     * Identifiant unique du message (UUID).
     * Généré automatiquement par le service pour tracer et identifier chaque message.
     * Utile pour le debugging, le monitoring et la corrélation des logs.
     */
    private String messageId;
}
