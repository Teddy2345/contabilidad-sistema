package com.contabilidad.billing.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String INVOICE_EXCHANGE = "accounting.exchange";
    public static final String INVOICE_QUEUE = "invoice.created.queue";
    public static final String INVOICE_ROUTING_KEY = "invoice.created";

    @Bean
    public Queue invoiceCreatedQueue() {
        return new Queue(INVOICE_QUEUE, true);
    }

    @Bean
    public DirectExchange accountingExchange() {
        return new DirectExchange(INVOICE_EXCHANGE);
    }

    @Bean
    public Binding invoiceBinding() {
        return BindingBuilder.bind(invoiceCreatedQueue()).to(accountingExchange()).with(INVOICE_ROUTING_KEY);
    }

    // Conversor JSON para serializar objetos automáticamente
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    // Configuramos RabbitTemplate con el conversor JSON
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter());
        return template;
    }
}