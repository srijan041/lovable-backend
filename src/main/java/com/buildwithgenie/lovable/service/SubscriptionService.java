package com.buildwithgenie.lovable.service;

import com.buildwithgenie.lovable.dto.subscription.CheckoutRequest;
import com.buildwithgenie.lovable.dto.subscription.CheckoutResponse;
import com.buildwithgenie.lovable.dto.subscription.PortalResponse;
import com.buildwithgenie.lovable.dto.subscription.SubscriptionResponse;
import org.jspecify.annotations.Nullable;

public interface SubscriptionService {
    SubscriptionResponse getUserSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
