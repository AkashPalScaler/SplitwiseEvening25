package com.scaler.splitwise.Commands;

import com.scaler.splitwise.Controllers.SettleUpController;
import com.scaler.splitwise.DTOs.ResponseStatus;
import com.scaler.splitwise.DTOs.SettleUpGroupRequestDTO;
import com.scaler.splitwise.DTOs.SettleUpGroupResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;

@Component
public class SettleUpGroup implements Command{
    @Autowired
    SettleUpController settleUpController;

    @Override
    public boolean match(String[] input) {
        return "settleGroup".equals(input[0]);
    }

    @Override
    public void execute(String[] input) {
        Long groupId = Long.parseLong(input[1]);
        SettleUpGroupRequestDTO requestDTO = new SettleUpGroupRequestDTO();
        requestDTO.setGroupId(groupId);

        SettleUpGroupResponseDTO responseDTO = settleUpController.settleUpGroup(requestDTO);

        if(responseDTO.getStatus().equals(ResponseStatus.SUCCESS)){
            System.out.println(responseDTO.getMessage());
            System.out.println(responseDTO.getExpenses());
        }else{
            System.out.println(responseDTO.getMessage());
        }
    }
}
