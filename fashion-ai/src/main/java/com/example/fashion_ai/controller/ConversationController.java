
package com.example.fashion_ai.controller;

import com.example.fashion_ai.dto.ConversationRequest;
import com.example.fashion_ai.dto.ChatResponse;
import com.example.fashion_ai.service.ConversationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {

    private static final Logger log =
            LoggerFactory.getLogger(ConversationController.class);

    private final ConversationService conversationService;

    public ConversationController(
            ConversationService conversationService) {

        this.conversationService = conversationService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody ConversationRequest request) {

        log.info("========== CHAT REQUEST STARTED ==========");

        try {

            if (jwt == null) {
                log.error("JWT is null.");
                throw new IllegalStateException(
                        "Authentication token is missing."
                );
            }

            Number userIdClaim = jwt.getClaim("userId");

            if (userIdClaim == null) {
                log.error("userId claim is missing from JWT.");
                throw new IllegalStateException(
                        "Customer ID is missing from JWT."
                );
            }

            Long customerId = userIdClaim.longValue();

            String jwtToken = jwt.getTokenValue();

            String conversationId = request.getConversationId();
            String message = request.getMessage();

            log.info("Customer ID: {}", customerId);
            log.info("Received conversation ID: {}", conversationId);
            log.info("Received message: {}", message);

            if (conversationId == null || conversationId.isBlank()) {
                throw new IllegalArgumentException(
                        "Conversation ID cannot be empty."
                );
            }

            if (message == null || message.isBlank()) {
                throw new IllegalArgumentException(
                        "Message cannot be empty."
                );
            }

            log.info("Calling ConversationService...");

            ChatResponse response = conversationService.chat(
                    customerId,
                    conversationId,
                    message,
                    jwtToken
            );

            log.info("Chat response generated successfully.");
            log.info("========== CHAT REQUEST COMPLETED ==========");

            return response;

        } catch (Exception e) {

            log.error("Controller error occurred.", e);
            throw e;
        }
    }
}
