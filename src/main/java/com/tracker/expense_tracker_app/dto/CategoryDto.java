package com.tracker.expense_tracker_app.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        description = "Category DTO between client and server"
)
public record CategoryDto(Long id,
                          @Schema(
                                  description = "Category Name"
                          )
                          String name) {
}
