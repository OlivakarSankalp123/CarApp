package com.sellcar.service;

import com.sellcar.entity.Agent;
import com.sellcar.entity.Area;
import com.sellcar.entity.CustomerVisit;
import com.sellcar.repository.AgentRepository;
import com.sellcar.repository.AreaRepository;
import com.sellcar.repository.CustomerVisitRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CRMService {

    private final AreaRepository areaRepository;
    private final CustomerVisitRepository customerVisitRepository;
    private final AgentRepository agentRepository;
    private SMSService smsService;

    public CRMService(AreaRepository areaRepository,
                      CustomerVisitRepository customerVisitRepository,
                      AgentRepository agentRepository, SMSService smsService) {
        this.areaRepository = areaRepository;
        this.customerVisitRepository = customerVisitRepository;
        this.agentRepository = agentRepository;
        this.smsService = smsService;
    }

    public List<Area> findAgent(Long pincode) {
        List<Area> area = areaRepository.findByPincode(pincode);
        return area;
    }

    public List<CustomerVisit> findCustomerForVisit() {
        List<CustomerVisit> customerVisits = customerVisitRepository.findAll();
        return customerVisits;
    }

    public String allocatedAgent(Long customerId, Long agentId) {
        Optional<CustomerVisit> OpcustomerVisit = customerVisitRepository.findById(customerId);
        if(OpcustomerVisit.isEmpty()){
            return "Customer Details not found!";
        }
        CustomerVisit customerVisit = OpcustomerVisit.get();
        Optional<Agent> opAgent = agentRepository.findById(agentId);
        if(opAgent.isEmpty()){
            return "Agent not find out.";
        }
        Agent agent = opAgent.get();
        customerVisit.setAgent(agent);
        customerVisitRepository.save(customerVisit);
        smsService.sendSMS("+918767516781","Agent is now allocated - 9632629033");
        return "Agent Allocated Successfully";
    }
}
