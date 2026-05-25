package br.mackenzie.RatingMusic.controller.dto;

public record AuthRequest(
        String email,
        String password
) {}
