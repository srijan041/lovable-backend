package com.buildwithgenie.lovable.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectFile {

    Long id;

    Project projectId;

    String path;
    String objectKey;

    User createdBy;
    User updatedBy;

    Instant createdAt;
    Instant updatedAt;
}
