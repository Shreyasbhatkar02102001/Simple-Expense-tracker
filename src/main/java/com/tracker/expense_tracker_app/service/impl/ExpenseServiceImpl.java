package com.tracker.expense_tracker_app.service.impl;

import com.tracker.expense_tracker_app.dto.CategoryDto;
import com.tracker.expense_tracker_app.dto.ExpenseDto;
import com.tracker.expense_tracker_app.entity.Category;
import com.tracker.expense_tracker_app.entity.Expense;
import com.tracker.expense_tracker_app.exception.CategoryException;
import com.tracker.expense_tracker_app.exception.ExpenseException;
import com.tracker.expense_tracker_app.exception.ResourceNotFoundException;
import com.tracker.expense_tracker_app.mapper.CategoryMapper;
import com.tracker.expense_tracker_app.mapper.ExpenseMapper;
import com.tracker.expense_tracker_app.repository.CategoryRepository;
import com.tracker.expense_tracker_app.repository.ExpenseRepository;
import com.tracker.expense_tracker_app.service.ExpenseService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@AllArgsConstructor
@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final CategoryRepository categoryRepository;
    private ExpenseRepository expenseRepository;

    @Override
    public ExpenseDto saveExpense(ExpenseDto expenseDto) {
        // map dto to entity
        Expense expense = ExpenseMapper.mapToExpense(expenseDto);
        // save entity
        Expense savedExpense = expenseRepository.save(expense);
        // map entity to dto
        return ExpenseMapper.mapToExpenseDto(savedExpense);
    }

    @Override
    public ExpenseDto getExpenseById(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Expense not found by id - "+id));

        return ExpenseMapper.mapToExpenseDto(expense);
    }

    @Override
    public List<ExpenseDto> getAllExpenses() {

        List<Expense> expenses = expenseRepository.findAll();

        return expenses.stream()
                .map(ExpenseMapper::mapToExpenseDto)
                .toList();
    }

    @Override
    public ExpenseDto updateExpense(Long id, ExpenseDto expenseDto) {
        // fetch by id
        Expense savedExpense = expenseRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Expense not found by id - "+ id));

        // set amount and D+date
        savedExpense.setAmount(expenseDto.amount());
        savedExpense.setExpenseDate(expenseDto.expenseDate());
        // set category
        if (expenseDto.categoryDto() != null) {
            Category category = categoryRepository.findById(expenseDto.categoryDto().id())
                    .orElseThrow(()-> new ResourceNotFoundException("Category not found by Id : "+expenseDto.categoryDto().id()));

            savedExpense.setCategory(category);
        }
        // update expense
        Expense updatedExpense = expenseRepository.save(savedExpense);

        return ExpenseMapper.mapToExpenseDto(updatedExpense);
    }

    @Override
    public void deleteExpenseById(Long id) {

        Expense savedExpense = expenseRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Expense not found by id - "+id));

        expenseRepository.delete(savedExpense);
    }
}
