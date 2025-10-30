package org.example.core.event;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

public record EventDetails(
        @JsonUnwrapped EventSummary summary,
        @JsonProperty(required = true) String description) {
}
