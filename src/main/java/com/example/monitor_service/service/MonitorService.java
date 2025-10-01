package com.example.monitor_service.service;


import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.Session;
import org.springframework.integration.file.remote.session.SessionFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MonitorService {

    private final KafkaTemplate<String,String> kafkaTemplate;

    public MonitorService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void sendMessage(String topic_name,String message){
        kafkaTemplate.send(topic_name,message);
    }



}
