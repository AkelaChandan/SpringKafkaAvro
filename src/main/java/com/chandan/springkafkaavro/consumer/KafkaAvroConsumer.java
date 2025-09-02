package com.chandan.springkafkaavro.consumer;


import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.chandan.springkafkaavro.dto.Employee;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class KafkaAvroConsumer {

	@KafkaListener(topics = "${topic.name}")
    public void read(ConsumerRecord<String, Employee> consumerRecord) {
        String key = consumerRecord.key();
        Employee employee = consumerRecord.value();
        log.info("Avro message received for key : " + key + " value : " + employee.toString());
        log.info("Avro message recived with \n"
        		+ "Offset = " + consumerRecord.offset() + " \n"
        		+ "partition = " + consumerRecord.partition() + " \n"
        		+ "timestamp = " + consumerRecord.timestamp() + " \n"
        		+ "topic = " + consumerRecord.topic());

    }
	
}
