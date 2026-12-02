
package ru.example.microcredit_stub.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import ru.example.microcredit_stub.config.ProcessingProperties;
import ru.example.microcredit_stub.dto.AccountResponse;
import ru.example.microcredit_stub.dto.Debt;
import ru.example.microcredit_stub.dto.PaymentRequest;
import ru.example.microcredit_stub.dto.PaymentResponse;
import ru.example.microcredit_stub.dto.Contact;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProcessingService {

    private static final Logger log =
            LoggerFactory.getLogger(ProcessingService.class);

    private final ProcessingProperties processingProperties;

    public ProcessingService(ProcessingProperties processingProperties) {
        this.processingProperties = processingProperties;
    }

    // Проверка задолженностей по счету
    public AccountResponse checkAccount(String acc, int days) {

        log.info("Вызван метод checkAccount");

        int lastDigit = Character.getNumericValue(
                acc.charAt(acc.length() - 1)
        );

        boolean vipClient = lastDigit % 2 != 0;

        List<Debt> debts = new ArrayList<>();

        for (int i = 0; i < days; i++) {
            if (i % 2 == 0) {
                debts.add(new Debt(1000, "parking"));
            } else {
                debts.add(new Debt(3000, "gkh"));
            }
        }

        return new AccountResponse(
                acc,
                vipClient,
                false,
                acc + "111",
                debts
        );
    }

    // Подтверждение платежа
    public PaymentResponse processPayment(
            PaymentRequest request,
            String bankCode
    ) {

        log.info("Вызван метод processPayment");

        if (bankCode == null || bankCode.isEmpty()) {
            throw new IllegalArgumentException("BankCode is empty");
        }

        int telecomCount = 0;

        for (char digit : bankCode.toCharArray()) {
            if (digit < '0' || digit > '9') {
                throw new IllegalArgumentException(
                        "BankCode must contain only digits"
                );
            }

            telecomCount += digit - '0';
        }

        List<String> telecom = new ArrayList<>();

        String[] examples = {
                "43t5h7",
                "k8fg534",
                "67hr333f",
                "gj6iire"
        };

        for (int i = 0; i < telecomCount; i++) {
            if (i < examples.length) {
                telecom.add(examples[i]);
            } else {
                telecom.add("telecom" + (i + 1));
            }
        }

        Contact contact = new Contact(
                "HL pay company",
                telecom
        );

        return new PaymentResponse(
                request.getTransaction_id(),
                "2345678997",
                "accepted",
                List.of(contact)
        );
    }

    // Удаление транзакции
    public void clearTransaction(String id) {

        log.info("Вызван метод clearTransaction");

        try {
            Thread.sleep(
                    processingProperties.getDeleteDelay() * 1000L
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            log.error("Прерывание удаления транзакции", e);

            throw new RuntimeException(
                    "Transaction deletion was interrupted", e
            );
        }

        log.info("Удаление транзакции завершено");
    }
}
