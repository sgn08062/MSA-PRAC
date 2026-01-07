package com.example.order.component;

import com.example.order.feign.DeliveryFeignService;
import com.example.order.rabbitmq.RabbitMqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@RestController
public class OrderController {
    //페인클라이언트
    @Autowired
    private DeliveryFeignService deliveryFeignService;

    @Autowired
    private RabbitMqService rabbitMqService;

    @GetMapping("/api/order/hello")
    public ResponseEntity<String> hello() {
        return new ResponseEntity<>("Order hello", HttpStatus.OK);
    }

    @PostMapping("/api/order")
    public ResponseEntity<String> order(@RequestBody Order order) {

        String orderId = order.getOrderId();
        String address = "서울시 강남구";
        //배송서비스로 데이터를 전송하는 예제
        //1st HttpClient
//        try {
//            HttpClient client = HttpClient.newHttpClient();
//            HttpRequest request = HttpRequest.newBuilder()
//                    .uri( URI.create( "http://localhost:8383/api/delivery") )
//                    .header("Content-Type", "application/x-www-form-urlencoded")
//                    .POST(HttpRequest.BodyPublishers.ofString("orderId=" + orderId + "&address=" + address))
//                    .build();
//
//            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//            System.out.println("응답 코드: " + response.statusCode());
//            System.out.println("응답 본문: " + response.body());
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        //2nd feignClient
//        deliveryFeignService.deliver(orderId, address);

        // 3nd 메시지큐
        try {
            rabbitMqService.sendMessage(orderId, address);
        }catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>("Order successful", HttpStatus.OK);
    }

}




