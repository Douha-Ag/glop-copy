package fr_shoploc.utilisateur.kafka;

import fr_shoploc.utilisateur.dto.InscriptionEvent;
import org.apache.kafka.clients.admin.NewTopic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurProducer {
    private NewTopic topic;
    private static final Logger LOGGER = LoggerFactory.getLogger(UtilisateurProducer.class);
    private KafkaTemplate<String, InscriptionEvent> kafkaTemplate;

    public UtilisateurProducer(KafkaTemplate<String, InscriptionEvent> kafkaTemplate, NewTopic topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }
    public void sendMessage(InscriptionEvent event)
    {
        try{
        LOGGER.info("Utilisateur event => {}", event);
        Message<InscriptionEvent> message = MessageBuilder
                .withPayload(event)
                .setHeader(KafkaHeaders.TOPIC, topic.name())
                .setHeader(KafkaHeaders.KEY, event.utilisateurId().toString())
                .build();
        kafkaTemplate.send(message);
    } catch(Exception e){
            LOGGER.warn("Evénement d'inscription non publié : {}", e.getMessage());
        }
}}
