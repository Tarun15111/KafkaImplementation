package com.kafka.order_service.kafka;

import com.kafka.base_domains.dto.Order;
import org.apache.kafka.clients.admin.NewTopic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import com.kafka.base_domains.dto.OrderEvent;


@Service
public class OrderProducer {

    private NewTopic newTopic;
    private KafkaTemplate<String, OrderEvent> kafkaTemplate;

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderProducer.class);

    public OrderProducer(NewTopic newTopic, KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.newTopic = newTopic;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void  sendMessage(OrderEvent orderEvent){
        LOGGER.info(String.format("Order Event: %s", orderEvent.toString()));

        // Creating the message
        Message<OrderEvent> message = MessageBuilder
                                    .withPayload(orderEvent)
                                    .setHeader(KafkaHeaders.TOPIC, newTopic.name())
                                    .build();
        kafkaTemplate.send(message);

    }

}
