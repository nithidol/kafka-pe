package com.example.kafka_procedure.controller;

import com.example.kafka_procedure.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class LoadController {

    private final KafkaProducerService producer;

    @PostMapping("/load")
    public String generate(@RequestParam int count) {

        String payload = generateJsonPayload(100);

        for (int i = 0; i < count; i++) {
            producer.send(payload);
        }

        return "Sent " + count + " messages";
    }

    private String generateJsonPayload(int sizeInKb) {
        Map<String, Object> data = new HashMap<>();
        data.put("id", UUID.randomUUID().toString());
        data.put("timestamp", System.currentTimeMillis());
        data.put("data", generateLargePayload(sizeInKb));
        return new ObjectMapper().writeValueAsString(data);
    }

    private String generateLargePayload(int sizeInKb) {
        StringBuilder sb = new StringBuilder(sizeInKb * 1024);
        for (int i = 0; i < sizeInKb * 1024; i++) {
            sb.append((char) ('A' + (i % 26)));
        }
        return sb.toString();
    }

    //docker exec -it kafka-single kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group lag-demo-group

    //docker exec -it kafka-single kafka-consumer-groups --bootstrap-server localhost:9092 --delete --topic lag-demo-topic

    //watch -n 1 "docker exec kafka-single kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group lag-demo-group"

    //while($true) { Clear-Host; docker exec kafka-single kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group lag-demo-group; Start-Sleep 1 }

    //while($true) { $ts = Get-Date -Format "HH:mm:ss"; echo "Time: $ts" >> "D:/workspaces/kafka-pe/result/kafka-lag-scenario-a.txt"; docker exec kafka-single kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group lag-demo-group >> "D:/workspaces/kafka-pe/result/kafka-lag-scenario-a.txt"; echo "`n" >> "D:/workspaces/kafka-pe/result/kafka-lag-scenario-a.txt"; Start-Sleep -Seconds 1 }

    //while($true) { $ts = Get-Date -Format "HH:mm:ss"; echo "Time: $ts" >> "D:/workspaces/kafka-pe/result/kafka-lag-scenario-b.txt"; docker exec kafka-single kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group lag-demo-group >> "D:/workspaces/kafka-pe/result/kafka-lag-scenario-b.txt"; echo "`n" >> "D:/workspaces/kafka-pe/result/kafka-lag-scenario-b.txt"; Start-Sleep -Seconds 1 }
}
