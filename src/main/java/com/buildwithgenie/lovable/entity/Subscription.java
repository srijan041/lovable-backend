package com.buildwithgenie.lovable.entity;

import com.buildwithgenie.lovable.enums.SubscriptionStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Subscription {

    Long id;

    User user;

    Plan plan;

    String stripeCustomerId;
    String stripeSubscriptionId;

    SubscriptionStatus status;

    Instant currentPeriodStart;
    Instant currentPeriodEnd;
    Boolean cancelAtPeriodEnd;
    // TODO: Add subscription history - like when first taken, then when cancelled.
    // Basically Array of Subscription

    Instant createdAt;
    Instant updatedAt;
}
