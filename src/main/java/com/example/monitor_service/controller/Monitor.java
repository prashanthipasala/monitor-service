package com.example.monitor_service.controller;

import com.example.monitor_service.MonitorServiceApplication;
import com.example.monitor_service.service.MonitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Monitor {

    @Autowired
    private MonitorService monitorService;


    @PostMapping("/send")
    public void send(@RequestBody String message){
        String topic_name="files_monitored";
        monitorService.sendMessage(topic_name,message);
    }

}
