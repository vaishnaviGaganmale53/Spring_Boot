package com.Marvellousassign.springboot_assignment57.controller;

import com.Marvellousassign.springboot_assignment57.Service.MessageService;
import org.springframework.web.bind.annotation.RestController;

import com.Marvellousassign.springboot_assignment57.Service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class InfoController
{
    private final MessageService messageService;

    @Autowired
    public InfoController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/info")
    public String getInfo() {
        return messageService.getInfoMessage();
    }
}
