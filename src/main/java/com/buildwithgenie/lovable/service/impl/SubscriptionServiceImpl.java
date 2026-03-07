package com.buildwithgenie.lovable.service.impl;

import com.buildwithgenie.lovable.dto.subscription.CheckoutRequest;
import com.buildwithgenie.lovable.dto.subscription.CheckoutResponse;
import com.buildwithgenie.lovable.dto.subscription.PortalResponse;
import com.buildwithgenie.lovable.dto.subscription.SubscriptionResponse;
import com.buildwithgenie.lovable.service.SubscriptionService;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getUserSubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}
