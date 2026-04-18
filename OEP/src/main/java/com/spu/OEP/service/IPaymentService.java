package com.spu.OEP.service;

import com.spu.OEP.DTO.PaymentDTO;
import com.spu.OEP.model.Transaction;

public interface IPaymentService {
    public Transaction handlePaymentProcess(PaymentDTO paymentDTO);
}
