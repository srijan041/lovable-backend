package com.buildwithgenie.lovable.service.impl;

import com.buildwithgenie.lovable.dto.subscription.PlanLimitResponse;
import com.buildwithgenie.lovable.dto.subscription.UsageTodayResponse;
import com.buildwithgenie.lovable.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
