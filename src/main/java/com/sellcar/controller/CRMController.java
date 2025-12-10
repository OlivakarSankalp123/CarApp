package com.sellcar.controller;

import com.sellcar.entity.Area;
import com.sellcar.entity.CustomerVisit;
import com.sellcar.service.CRMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/crm")
public class CRMController {

    @Autowired
    private CRMService crmService;

    @GetMapping("/search-agent")
    public ResponseEntity<List<Area>> findAgentByPincode(@RequestParam Long pincode){
        List<Area> agent = crmService.findAgent(pincode);
        return new ResponseEntity<>(agent, HttpStatus.OK);
    }

    @GetMapping("/getAllCustomerForVisit")
    public ResponseEntity<List<CustomerVisit>> findAllCustomerForVisit(){
        List<CustomerVisit> customerVisits = crmService.findCustomerForVisit();
        return new ResponseEntity<>(customerVisits,HttpStatus.OK);
    }

    @PutMapping("/allocated-Agent")
    public ResponseEntity<String> allocateAgent(@RequestParam Long customerId,@RequestParam Long agentId){
        String allocateAgent = crmService.allocatedAgent(customerId,agentId);
        return new ResponseEntity<>(allocateAgent,HttpStatus.OK);
    }
}
