package com.sellcar.controller;

import com.sellcar.payload.AgentDetailsDto;
import com.sellcar.payload.AreaDetailsDto;
import com.sellcar.service.ContentManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/contentManager")
public class ContentManagerController {

    @Autowired
    private ContentManagerService contentManagerService;

    @PostMapping("/register-agentDetails")
    public String registrationAgent(@RequestBody AgentDetailsDto agentDto){
        String registerAgent = contentManagerService.agentRegistration(agentDto);
        return registerAgent;
    }

}
