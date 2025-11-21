package com.tracker.expense_tracker_app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(
        description = "Expense DTO to transfer data between client and server"
)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ExpenseDto(Long id,
                         @Schema(
                                 description = "Expense Amount"
                         )
                         BigDecimal amount,
                         @Schema(
                                 description = "Expense Date"
                         )
                         LocalDate expenseDate,
                         @Schema(
                                 description = "Associated Category"
                         )
                         CategoryDto categoryDto) {
}

