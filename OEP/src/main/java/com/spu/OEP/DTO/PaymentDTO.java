package com.spu.OEP.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class PaymentDTO {
    private String cardNumber;
    private BigDecimal amount;
}
