package com.buildwithgenie.lovable.entity;

import com.buildwithgenie.lovable.enums.ProjectMemberRole;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectMember {

    Project project;

    User user;

    ProjectMemberRole role;

    User invitedBy;

    Instant invitedAt;
}
