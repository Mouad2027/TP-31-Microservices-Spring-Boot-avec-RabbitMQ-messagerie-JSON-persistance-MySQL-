package com.goaichimouad.amqp.sender;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Tests d'intégration pour AmqpMessageSenderApplication.
 * Vérifie que le contexte Spring Boot se charge correctement avec toutes les configurations.
 * 
 * <p>Ces tests utilisent @SpringBootTest pour charger le contexte complet de l'application
 * et @ActiveProfiles("test") pour activer le profil de test avec la configuration spécifique.</p>
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@SpringBootTest
@ActiveProfiles("test")
class AmqpMessageSenderApplicationTests {

    /**
     * Test de vérification du chargement du contexte Spring.
     * Ce test vérifie que toutes les beans et configurations sont correctement initialisés
     * sans erreurs. C'est un test de sanité de base pour valider la configuration globale.
     */
    @Test
    void contextLoads() {
        // Vérifie que le contexte Spring se charge avec succès
    }
}
