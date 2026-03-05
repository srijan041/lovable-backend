package com.buildwithgenie.lovable.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Plan {
    Long id;
    String name;

    String stripePriceId;
    Integer maxTokensPerDay; // TODO: Change to maxTokensAvailable
    Integer maxPreviews;
    Boolean unlimitedAi;    // unlimited access to LLM, ignore maxTokensPerDay if true

    Boolean active;

}
