package org.example.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example.app")
public class AppConfig {
    // Жодних методів!
    // Тільки анотації, які вказують Spring, де шукати твої сервіси та контролери.
}