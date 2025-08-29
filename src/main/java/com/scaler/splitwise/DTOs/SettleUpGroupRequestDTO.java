package com.scaler.splitwise.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SettleUpGroupRequestDTO {
    // Long userId; -> Auth Header -> JWT -> decode(JWT) -> userID
    Long groupId;
}
