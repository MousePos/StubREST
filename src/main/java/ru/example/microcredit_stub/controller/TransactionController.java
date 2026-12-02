
package ru.example.microcredit_stub.controller;

import jakarta.servlet.http.HttpServletResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.*;

import ru.example.microcredit_stub.service.ProcessingService;

import java.io.IOException;

@RestController
@RequestMapping("/v1/transactions")
@Tag(
    name = "Transactions",
    description = "API управления транзакциями процессинга"
)
public class TransactionController {

    private final ProcessingService processingService;

    public TransactionController(ProcessingService processingService) {
        this.processingService = processingService;
    }

    @DeleteMapping("/cleare/{id}")
    @Operation(
        summary = "Удалить транзакцию процессинга",
        description = "Удаляет транзакцию с заданным идентификатором. " +
                      "Время ответа зависит от активного профиля: " +
                      "1 секунда по умолчанию, 2 секунды для test1, " +
                      "4 секунды для test2."
    )
    @ApiResponse(
        responseCode = "100",
        description = "Транзакция удалена",
        content = @Content(
            mediaType = "text/plain",
            examples = @ExampleObject(
                value = "deleted success"
            )
        )
    )
    public void clearTransaction(

            @Parameter(
                description = "Идентификатор удаляемой транзакции",
                example = "12345",
                required = true
            )
            @PathVariable String id,

            HttpServletResponse response
    ) throws IOException {

        processingService.clearTransaction(id);

        response.setStatus(100);
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("deleted success");
        response.getWriter().flush();
    }
}
