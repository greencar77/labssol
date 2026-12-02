package com.example.kafka.model;

import java.time.Instant;
import java.util.UUID;

public record DemoMessage(UUID id, Instant timestamp, String value) {
}
