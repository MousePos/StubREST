
package ru.example.microcredit_stub.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ru.example.microcredit_stub.dto.AccountResponse;
import ru.example.microcredit_stub.dto.PaymentRequest;
import ru.example.microcredit_stub.dto.PaymentResponse;
import ru.example.microcredit_stub.service.ProcessingService;

@RestController
@RequestMapping("/v2")
@Tag(
    name = "Processing",
    description = "API системы процессинга микрокредитов"
)
public class ProcessingController {

    private final ProcessingService processingService;

    public ProcessingController(ProcessingService processingService) {
        this.processingService = processingService;
    }

    @GetMapping("/checkAccount")
    @Operation(
        summary = "Проверить задолженности клиента",
        description = "Возвращает информацию о клиенте и его задолженностях по счёту."
    )
    @ApiResponse(
        responseCode = "202",
        description = "Информация о клиенте успешно получена",
        content = @Content(
            mediaType = "application/json",
            examples = @ExampleObject(
                value = """
                {
                    "account": "1234567890",
                    "vip-client": false,
                    "blocked": false,
                    "inn": "1234567890111",
                    "debt": [
                        {
                            "sum": 1000,
                            "description": "parking"
                        },
                        {
                            "sum": 3000,
                            "description": "gkh"
                        }
                    ]
                }
                """
            )
        )
    )
    public ResponseEntity<AccountResponse> checkAccount(

            @Parameter(
                description = "Номер счёта клиента",
                example = "1234567890",
                required = true
            )
            @RequestParam String acc,

            @Parameter(
                description = "Количество задолженностей в ответе",
                example = "2",
                required = true
            )
            @RequestParam int days) {

        AccountResponse response = processingService.checkAccount(acc, days);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(response);
    }

    @PostMapping("/payment/")
    @Operation(
        summary = "Подтвердить платёж",
        description = "Принимает информацию о платеже и возвращает результат его обработки."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Платёж успешно принят",
        content = @Content(
            mediaType = "application/json",
            examples = @ExampleObject(
                value = """
                {
                    "transaction_id": "T-342-67777",
                    "bank_bik": "2345678997",
                    "status": "accepted",
                    "contact": [
                        {
                            "name": "HL pay company",
                            "telecom": [
                                "43t5h7",
                                "k8fg534",
                                "67hr333f",
                                "gj6iire"
                            ]
                        }
                    ]
                }
                """
            )
        )
    )
    public ResponseEntity<PaymentResponse> processPayment(

            @Parameter(
                description = "Код банка. Количество строк telecom зависит от суммы его цифр.",
                example = "22",
                required = true
            )
            @RequestHeader("BankCode") String bankCode,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Данные платежа",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                        value = """
                        {
                            "transaction_id": "T-342-67777",
                            "sum": 133.12,
                            "need_processing": true
                        }
                        """
                    )
                )
            )
            @org.springframework.web.bind.annotation.RequestBody
            PaymentRequest request) {

        PaymentResponse response = processingService.processPayment(request, bankCode);

        String processingTime = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("ProcessingTIme", processingTime)
                .body(response);
    }
}
