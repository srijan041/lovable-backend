package com.buildwithgenie.lovable.dto.project;

import java.time.Instant;

public record FileNode(
        String path,
        Instant modifiedAt,
        Double size,
        String type
) {
}
