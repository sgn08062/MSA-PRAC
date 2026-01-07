package com.example.order.rabbitmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class RabbitMqService {

    @Autowired
    private RabbitTemplate rabbitTemplate; //메시지큐
    @Value("${order.queue}")
    private String queueName; //전달할 큐이름

    public void sendMessage(String orderId, String address) throws InterruptedException {
        //fallback
        boolean messageNotSend = true;
        while(messageNotSend) {
            try {
                Map<String, String> map = new HashMap<>();
                map.put("orderId", orderId);
                map.put("address", address);
                rabbitTemplate.convertAndSend(queueName, map);
                messageNotSend = false; //탈출
                log.info("queue sent success");

            } catch (Exception e) {
                log.info("queue send error: 5초후 재시도 합니다.");
                Thread.sleep(5000);
            }
        }


    }
}
