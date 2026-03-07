package com.buildwithgenie.lovable.service;

import com.buildwithgenie.lovable.dto.subscription.PlanResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface PlanService {
    List<PlanResponse> getAllActivePlans();
}
