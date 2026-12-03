package com.example.kafka.model;

import java.util.UUID;

public record DemoMessage(UUID id, String value) {
}
