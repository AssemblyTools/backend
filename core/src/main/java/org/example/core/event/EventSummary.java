package org.example.core.event;

import com.fasterxml.jackson.annotation.JsonProperty;


public record EventSummary(
        @JsonProperty(required = true) String id,
        @JsonProperty(required = true) String title) {
}
