package com.scaler.splitwise.DTOs;

import com.scaler.splitwise.Models.Expense;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SettleUpGroupResponseDTO {
    List<Expense> expenses;
    String message;
    ResponseStatus status;
}
