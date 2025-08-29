package com.scaler.splitwise.Controllers;

import com.scaler.splitwise.DTOs.ResponseStatus;
import com.scaler.splitwise.DTOs.SettleUpGroupRequestDTO;
import com.scaler.splitwise.DTOs.SettleUpGroupResponseDTO;
import com.scaler.splitwise.Models.Expense;
import com.scaler.splitwise.Services.SettleUpService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;


@Getter
@Setter
@Controller
public class SettleUpController {
    @Autowired
    private SettleUpService settleUpService;
    public SettleUpGroupResponseDTO settleUpGroup(SettleUpGroupRequestDTO requestDTO){
        SettleUpGroupResponseDTO responseDTO = new SettleUpGroupResponseDTO();
        try{
            List<Expense> expenses = settleUpService.settleUpGroup(requestDTO.getGroupId());
            responseDTO.setMessage("Please complete these transactions to settle up");
            responseDTO.setExpenses(expenses);
            responseDTO.setStatus(ResponseStatus.SUCCESS);

        }catch(Exception e){
            System.out.println("Error in settling group :" + e.getMessage());
            responseDTO.setStatus(ResponseStatus.FAILURE);
            responseDTO.setMessage(e.getMessage());
        }
        return responseDTO;
    }
}
