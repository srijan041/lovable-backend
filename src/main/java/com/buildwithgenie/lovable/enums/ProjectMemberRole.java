package com.buildwithgenie.lovable.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

public enum ProjectMemberRole {
    OWNER("owner"),
    EDITOR("editor"),
    VIEWER("viewer");

    private final String value;

    ProjectMemberRole(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
