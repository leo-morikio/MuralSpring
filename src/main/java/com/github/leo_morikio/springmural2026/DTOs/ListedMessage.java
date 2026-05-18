// ListedMessage.java
package com.github.leo_morikio.springmural2026.DTOs;

public record ListedMessage(
        String from,
        String to,
        String message,
        String timestamp
) {}