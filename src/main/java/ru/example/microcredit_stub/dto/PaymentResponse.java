package ru.example.microcredit_stub.dto;

import java.util.List;

public class PaymentResponse {

    private String transaction_id;

    private String bank_bik;

    private String status;

    private List<Contact> contact;

    public PaymentResponse() {
    }

    public PaymentResponse(
            String transaction_id,
            String bank_bik,
            String status,
            List<Contact> contact
    ) {
        this.transaction_id = transaction_id;
        this.bank_bik = bank_bik;
        this.status = status;
        this.contact = contact;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public String getBank_bik() {
        return bank_bik;
    }

    public void setBank_bik(String bank_bik) {
        this.bank_bik = bank_bik;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Contact> getContact() {
        return contact;
    }

    public void setContact(List<Contact> contact) {
        this.contact = contact;
    }
}