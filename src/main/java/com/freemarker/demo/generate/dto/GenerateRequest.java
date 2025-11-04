package com.freemarker.demo.generate.dto;

import lombok.Data;

@Data
public class GenerateRequest {
    private String messageDate;
    private String messageId;
    private String amount;
}
