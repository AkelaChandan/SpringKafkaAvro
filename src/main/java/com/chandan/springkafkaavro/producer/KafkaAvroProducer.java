package com.chandan.springkafkaavro.producer;

import java.util.concurrent.CompletableFuture;

import org.apache.kafka.common.Uuid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import com.chandan.springkafkaavro.dto.Employee;


@Service
public class KafkaAvroProducer {

	@Value("${topic.name}")
	private String topicName;
	
	@Autowired
	private KafkaTemplate<String, Employee> template;
	
	public void send(Employee employee) {
		CompletableFuture<SendResult<String,Employee>> future = template.send(topicName, Uuid.randomUuid().toString(), employee);
		future.whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println("Sent message=[" + employee +
                        "] with offset=[" + result.getRecordMetadata().offset() + "]");
            } else {
                System.out.println("Unable to send message=[" +
                        employee + "] due to : " + ex.getMessage());
            }
        });
	}
}
