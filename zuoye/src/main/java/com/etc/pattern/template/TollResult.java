package com.etc.pattern.template;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TollResult {
    private boolean success;
    private String message;
    private BigDecimal amount;

    public static TollResult success(String message, BigDecimal amount) {
        return new TollResult(true, message, amount);
    }

    public static TollResult failure(String message) {
        return new TollResult(false, message, BigDecimal.ZERO);
    }
}
