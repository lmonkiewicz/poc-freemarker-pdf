package com.freemarker.demo.generate.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionDto {
    private String senderAccount;
    private String receiverAccount;
    private BigDecimal amount;
    private String currency;
    private String title;
    private String orderDate;
    private String executionDate;
    private String iso20022Message;
}