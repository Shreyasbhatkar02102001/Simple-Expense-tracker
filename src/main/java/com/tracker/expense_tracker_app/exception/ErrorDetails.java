package com.tracker.expense_tracker_app.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(
        description = "ErrorDetails DTO to transfer to error response between client and server"
)
public record ErrorDetails(LocalDateTime timestamp,
                           @Schema(
                                   description = "Error Message"
                           )
                           String message,
                           @Schema(
                                   description = "Error details"
                           )
                           String details,
                           @Schema(
                                   description = "Error code"
                           )
                           String errorCode) {
}
