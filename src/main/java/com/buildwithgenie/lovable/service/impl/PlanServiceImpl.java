package com.buildwithgenie.lovable.service.impl;

import com.buildwithgenie.lovable.dto.subscription.PlanResponse;
import com.buildwithgenie.lovable.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }
}
