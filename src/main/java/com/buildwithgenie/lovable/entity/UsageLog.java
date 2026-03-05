package com.buildwithgenie.lovable.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UsageLog {

    Long id;
    User user;
    Project project;

    String action;  // what was he doing, maybe creating or updating

    Integer tokensUsed;
    Integer durationMs;

    String metadata;    //JSON metadata - {model_used, prompt_used} etc

    Instant createdAt;
}
