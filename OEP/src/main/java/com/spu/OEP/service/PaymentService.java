package com.spu.OEP.service;

import com.spu.OEP.DTO.PaymentDTO;
import com.spu.OEP.model.Transaction;
import com.spu.OEP.repository.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Profile("dev")
@Qualifier("dev-payment-service")
public class PaymentService implements IPaymentService{
    @Autowired
    TransactionRepo transactionRepo;
    private boolean validateCardNumber(String cardNumber){
        if (cardNumber==null)
            return false;
        return cardNumber.startsWith("4242") &&
                (cardNumber.length() >= 8 && cardNumber.length() <= 16);
    }

    @Override
    public Transaction handlePaymentProcess(PaymentDTO paymentDTO) {

            if(validateCardNumber(paymentDTO.getCardNumber())){
                return transactionRepo.save(Transaction.builder()
                        .amount(paymentDTO.getAmount())
                        .build());
            }
            return Transaction.builder().build();

    }
}
