package br.mackenzie.RatingMusic.controller.dto;

import java.util.UUID;

public record AuthResponse(
        boolean authenticated,

        UUID userId,

        String name
) {}
