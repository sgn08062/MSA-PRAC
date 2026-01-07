package com.example.delivery.rabbitmq;

import org.springframework.amqp.support.converter.SimpleMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class RabbitMqConfig {

    @Bean
    public SimpleMessageConverter  jsonMessageConverter() {
        // 맵타입의 큐메시지를, 자바의 맵타입으로 받을 수 있도록 역직렬화 설정
        SimpleMessageConverter converter = new SimpleMessageConverter();
        converter.setAllowedListPatterns(List.of("java.util.*"));
        return converter;
    }
}