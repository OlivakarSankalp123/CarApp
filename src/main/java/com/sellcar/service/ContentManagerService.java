package com.sellcar.service;

import com.sellcar.entity.Agent;
import com.sellcar.entity.Area;
import com.sellcar.payload.AgentDetailsDto;
import com.sellcar.payload.AreaDetailsDto;
import com.sellcar.repository.AgentRepository;
import com.sellcar.repository.AreaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContentManagerService {

    private final AgentRepository agentRepository;
    private final AreaRepository areaRepository;

    public ContentManagerService(AgentRepository agentRepository,
                                 AreaRepository areaRepository) {
        this.agentRepository = agentRepository;
        this.areaRepository = areaRepository;
    }

    public String agentRegistration(AgentDetailsDto agentDto) {
        if(agentRepository.existsByEmail(agentDto.getEmail())==true){
            return "Agent Email already use.";
        }
        if(agentRepository.existsByMobile(agentDto.getMobile())==true){
            return "Agent Mobile number already use.";
        }
        Agent agent = new Agent();
        agent.setName(agentDto.getName());
        agent.setEmail(agentDto.getEmail());
        agent.setMobile(agentDto.getMobile());
        agentRepository.save(agent);
        return "Agent Registration Details Successfully.";
    }

    public String addArea(AreaDetailsDto areaDto) {
        Optional<Agent> opAgent = agentRepository.findByName(areaDto.getAgentName());
        if(opAgent.isEmpty()){
            return "Agent not found.";
        }
        Agent agent = opAgent.get();
        Area area = new Area();
        area.setPincode(areaDto.getPincode());
        area.setAgent(agent);
        areaRepository.save(area);
        return "Area Details saved Successfully";
    }
}
