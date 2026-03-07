package com.buildwithgenie.lovable.service;

import com.buildwithgenie.lovable.dto.subscription.PlanLimitResponse;
import com.buildwithgenie.lovable.dto.subscription.UsageTodayResponse;
import org.jspecify.annotations.Nullable;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
