package com.buildwithgenie.lovable.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;


@Deprecated

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectOwnership {

    Project project;

    User user;
}
