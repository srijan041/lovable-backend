package com.buildwithgenie.lovable.entity;

import com.buildwithgenie.lovable.enums.ChatMessageRole;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {

    Long id;

    User user;

    ChatSession chatSession;

    String content;

    ChatMessageRole role;

    String toolCalls;   // JSON array of tools called

    Integer tokensUsed;

    Instant createdAt;

}
