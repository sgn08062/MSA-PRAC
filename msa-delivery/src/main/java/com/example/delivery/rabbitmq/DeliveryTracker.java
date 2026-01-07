package com.example.delivery.rabbitmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.Map;

@Slf4j
@Component
public class DeliveryTracker {

    //레빗큐의 변화가 있다면 리스너가 동작합니다.
    //객체역질렬화에 RabbitMQConfig 설정 필요
    @RabbitListener(queues = "${order.queue}")
    public void receiveMessage(Map<String, String> map) {
        log.info("메시지 큐에서 받은값:" + map.toString());
    }
}