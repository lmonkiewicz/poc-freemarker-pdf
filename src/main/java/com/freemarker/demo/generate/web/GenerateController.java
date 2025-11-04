package com.freemarker.demo.generate.web;

import com.freemarker.demo.generate.dto.ConfirmationStatus;
import com.freemarker.demo.generate.dto.GenerateRequest;
import com.freemarker.demo.generate.dto.Status;
import com.freemarker.demo.generate.dto.TransactionDto;
import com.freemarker.demo.generate.service.PdfGenerationService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.StringWriter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Slf4j
public class GenerateController {

    private final Configuration freemarkerConfig;
    private final PdfGenerationService pdfGenerationService;

    @PostMapping("/generate")
    public ConfirmationStatus generate(@RequestBody GenerateRequest request) {
        try {
            Template template = freemarkerConfig.getTemplate("confirmation.ftl");
            Map<String, Object> model = new HashMap<>();

            // Common data
            model.put("confirmationDate", LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

            // Create test transactions list
            List<TransactionDto> transactions = new ArrayList<>();

            // Transaction 1
            TransactionDto tx1 = new TransactionDto();
            tx1.setSenderAccount("PL12345678901234567890123456");
            tx1.setReceiverAccount("PL09876543210987654321098765");
            tx1.setAmount(new BigDecimal("1234.56"));
            tx1.setCurrency("PLN");
            tx1.setTitle("Przelew za fakturę FV/2023/10/01");
            tx1.setOrderDate(LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            tx1.setExecutionDate(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            tx1.setIso20022Message("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<Document xmlns=\"urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08\">\n    <FIToFICstmrCdtTrf>\n        <GrpHdr>\n            <MsgId>MSGID/202310271030/1</MsgId>\n            <CreDtTm>2023-10-27T10:30:00</CreDtTm>\n            <NbOfTxs>1</NbOfTxs>\n            <SttlmInf>\n                <SttlmMtd>INDA</SttlmMtd>\n            </SttlmInf>\n        </GrpHdr>\n        <CdtTrfTxInf>\n            <PmtId>\n                <InstrId>INSTRID/20231027/1</InstrId>\n                <EndToEndId>ENDTOENDID/20231027/1</EndToEndId>\n            </PmtId>\n            <IntrBkSttlmAmt Ccy=\"PLN\">1234.56</IntrBkSttlmAmt>\n            <InstdAmt Ccy=\"PLN\">1234.56</InstdAmt>\n            <ChrgBr>DEBT</ChrgBr>\n            <Dbtr>\n                <Nm>Jan Kowalski</Nm>\n            </Dbtr>\n            <DbtrAcct>\n                <Id>\n                    <IBAN>PL12345678901234567890123456</IBAN>\n                </Id>\n            </DbtrAcct>\n            <DbtrAgt>\n                <FinInstnId>\n                    <BICFI>BANKABIC</BICFI>\n                </FinInstnId>\n            </DbtrAgt>\n            <CdtrAgt>\n                <FinInstnId>\n                    <BICFI>BANKBBIC</BICFI>\n                </FinInstnId>\n            </CdtrAgt>\n            <Cdtr>\n                <Nm>Anna Nowak</Nm>\n            </Cdtr>\n            <CdtrAcct>\n                <Id>\n                    <IBAN>PL09876543210987654321098765</IBAN>\n                </Id>\n            </CdtrAcct>\n            <RmtInf>\n                <Ustrd>Przelew za fakturę FV/2023/10/01</Ustrd>\n            </RmtInf>\n        </CdtTrfTxInf>\n    </FIToFICstmrCdtTrf>\n</Document>");
            transactions.add(tx1);

            // Transaction 2
            TransactionDto tx2 = new TransactionDto();
            tx2.setSenderAccount("PL12345678901234567890123456");
            tx2.setReceiverAccount("PL11223344556677889900112233");
            tx2.setAmount(new BigDecimal("2500.00"));
            tx2.setCurrency("PLN");
            tx2.setTitle("Przelew za fakturę FV/2023/10/02");
            tx2.setOrderDate(LocalDate.now().minusDays(2).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            tx2.setExecutionDate(LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            tx2.setIso20022Message("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<Document xmlns=\"urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08\">\n    <FIToFICstmrCdtTrf>\n        <GrpHdr>\n            <MsgId>MSGID/202310271030/2</MsgId>\n            <CreDtTm>2023-10-27T10:30:00</CreDtTm>\n            <NbOfTxs>1</NbOfTxs>\n            <SttlmInf>\n                <SttlmMtd>INDA</SttlmMtd>\n            </SttlmInf>\n        </GrpHdr>\n        <CdtTrfTxInf>\n            <PmtId>\n                <InstrId>INSTRID/20231027/2</InstrId>\n                <EndToEndId>ENDTOENDID/20231027/2</EndToEndId>\n            </PmtId>\n            <IntrBkSttlmAmt Ccy=\"PLN\">2500.00</IntrBkSttlmAmt>\n            <InstdAmt Ccy=\"PLN\">2500.00</InstdAmt>\n            <ChrgBr>DEBT</ChrgBr>\n            <Dbtr>\n                <Nm>Jan Kowalski</Nm>\n            </Dbtr>\n            <DbtrAcct>\n                <Id>\n                    <IBAN>PL12345678901234567890123456</IBAN>\n                </Id>\n            </DbtrAcct>\n            <DbtrAgt>\n                <FinInstnId>\n                    <BICFI>BANKABIC</BICFI>\n                </FinInstnId>\n            </DbtrAgt>\n            <CdtrAgt>\n                <FinInstnId>\n                    <BICFI>BANKCBIC</BICFI>\n                </FinInstnId>\n            </CdtrAgt>\n            <Cdtr>\n                <Nm>Maria Wiśniewska</Nm>\n            </Cdtr>\n            <CdtrAcct>\n                <Id>\n                    <IBAN>PL11223344556677889900112233</IBAN>\n                </Id>\n            </CdtrAcct>\n            <RmtInf>\n                <Ustrd>Przelew za fakturę FV/2023/10/02</Ustrd>\n            </RmtInf>\n        </CdtTrfTxInf>\n    </FIToFICstmrCdtTrf>\n</Document>");
            transactions.add(tx2);

            // Transaction 3
            TransactionDto tx3 = new TransactionDto();
            tx3.setSenderAccount("PL12345678901234567890123456");
            tx3.setReceiverAccount("PL44556677889900112233445566");
            tx3.setAmount(new BigDecimal("750.30"));
            tx3.setCurrency("PLN");
            tx3.setTitle("Przelew za fakturę FV/2023/10/03");
            tx3.setOrderDate(LocalDate.now().minusDays(3).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            tx3.setExecutionDate(LocalDate.now().minusDays(2).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            tx3.setIso20022Message("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<Document xmlns=\"urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08\">\n    <FIToFICstmrCdtTrf>\n        <GrpHdr>\n            <MsgId>MSGID/202310271030/3</MsgId>\n            <CreDtTm>2023-10-27T10:30:00</CreDtTm>\n            <NbOfTxs>1</NbOfTxs>\n            <SttlmInf>\n                <SttlmMtd>INDA</SttlmMtd>\n            </SttlmInf>\n        </GrpHdr>\n        <CdtTrfTxInf>\n            <PmtId>\n                <InstrId>INSTRID/20231027/3</InstrId>\n                <EndToEndId>ENDTOENDID/20231027/3</EndToEndId>\n            </PmtId>\n            <IntrBkSttlmAmt Ccy=\"PLN\">750.30</IntrBkSttlmAmt>\n            <InstdAmt Ccy=\"PLN\">750.30</InstdAmt>\n            <ChrgBr>DEBT</ChrgBr>\n            <Dbtr>\n                <Nm>Jan Kowalski</Nm>\n            </Dbtr>\n            <DbtrAcct>\n                <Id>\n                    <IBAN>PL12345678901234567890123456</IBAN>\n                </Id>\n            </DbtrAcct>\n            <DbtrAgt>\n                <FinInstnId>\n                    <BICFI>BANKABIC</BICFI>\n                </FinInstnId>\n            </DbtrAgt>\n            <CdtrAgt>\n                <FinInstnId>\n                    <BICFI>BANKDBIC</BICFI>\n                </FinInstnId>\n            </CdtrAgt>\n            <Cdtr>\n                <Nm>Piotr Malinowski</Nm>\n            </Cdtr>\n            <CdtrAcct>\n                <Id>\n                    <IBAN>PL44556677889900112233445566</IBAN>\n                </Id>\n            </CdtrAcct>\n            <RmtInf>\n                <Ustrd>Przelew za fakturę FV/2023/10/03</Ustrd>\n            </RmtInf>\n        </CdtTrfTxInf>\n    </FIToFICstmrCdtTrf>\n</Document>");
            transactions.add(tx3);

            model.put("transactions", transactions);

            StringWriter stringWriter = new StringWriter();
            template.process(model, stringWriter);

            String htmlContent = stringWriter.toString();
            log.info("Generated HTML: {}", htmlContent);

            String pdfPath = pdfGenerationService.generateAndSavePdf(htmlContent);
            log.info("Generated PDF saved to: {}", pdfPath);

            return new ConfirmationStatus(UUID.randomUUID(), Status.READY);
        } catch (Exception e) {
            log.error("Error generating document", e);
            return new ConfirmationStatus(null, Status.ERROR);
        }
    }
}
