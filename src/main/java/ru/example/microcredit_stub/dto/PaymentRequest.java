
package ru.example.microcredit_stub.dto;

import java.math.BigDecimal;

public class PaymentRequest {

    private String transaction_id;
    private BigDecimal sum;
    private boolean need_processing;

    public PaymentRequest() {
    }

    public PaymentRequest(String transaction_id, BigDecimal sum, boolean need_processing) {
        this.transaction_id = transaction_id;
        this.sum = sum;
        this.need_processing = need_processing;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public BigDecimal getSum() {
        return sum;
    }

    public void setSum(BigDecimal sum) {
        this.sum = sum;
    }

    public boolean isNeed_processing() {
        return need_processing;
    }

    public void setNeed_processing(boolean need_processing) {
        this.need_processing = need_processing;
    }
}
