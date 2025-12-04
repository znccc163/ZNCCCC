package com.etc.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TollRequest {
    @NotBlank(message = "车牌号不能为空")
    private String plateNumber;

    @NotBlank(message = "闸口ID不能为空")
    private String gateId;
}
