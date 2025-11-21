package com.tracker.expense_tracker_app.controller;

import com.tracker.expense_tracker_app.dto.ExpenseDto;
import com.tracker.expense_tracker_app.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/expenses")
@Tag(name = "Expense Management", description = "APIs for managing expenses in the expense tracker application")
public class ExpenseController {

    private ExpenseService expenseService;

    @Operation(
            summary = "Create Expense",
            description = "Create a new expense and save it to the database"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Expense created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ExpenseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data"
            )
    })
    @PostMapping("/save")
    public ResponseEntity<ExpenseDto> saveExpense(
            @Parameter(description = "Expense data to create", required = true)
            @RequestBody ExpenseDto requestDto) {

        ExpenseDto savedExpense = expenseService.saveExpense(requestDto);
        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get Expense by ID",
            description = "Retrieve a specific expense from the database by its ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Expense retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ExpenseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Expense not found with the given ID"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseDto> getExpenseById(
            @Parameter(description = "ID of the expense to retrieve", required = true)
            @PathVariable("id") Long expenseId) {

        ExpenseDto expenseDto = expenseService.getExpenseById(expenseId);
        return new ResponseEntity<>(expenseDto, HttpStatus.OK);
    }

    @Operation(
            summary = "Get All Expenses",
            description = "Retrieve all expenses from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of expenses retrieved successfully",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ExpenseDto[].class)
            )
    )
    @GetMapping("/all")
    public ResponseEntity<List<ExpenseDto>> getAllExpenses() {

        List<ExpenseDto> expenses = expenseService.getAllExpenses();
        return new ResponseEntity<>(expenses, HttpStatus.OK);
    }

    @Operation(
            summary = "Update Expense",
            description = "Update an existing expense in the database"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Expense updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ExpenseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Expense not found with the given ID"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data"
            )
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<ExpenseDto> updateExpense(
            @Parameter(description = "ID of the expense to update", required = true)
            @PathVariable("id") Long id,
            @Parameter(description = "Updated expense data", required = true)
            @RequestBody ExpenseDto expenseDto) {

        ExpenseDto updatedExpense = expenseService.updateExpense(id, expenseDto);
        return new ResponseEntity<>(updatedExpense, HttpStatus.OK);
    }

    @Operation(
            summary = "Delete Expense",
            description = "Delete an expense from the database by its ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Expense deleted successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = String.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Expense not found with the given ID"
            )
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteExpenseById(
            @Parameter(description = "ID of the expense to delete", required = true)
            @PathVariable("id") Long expenseId) {

        expenseService.deleteExpenseById(expenseId);
        return new ResponseEntity<>("Expense deleted", HttpStatus.OK);
    }
}