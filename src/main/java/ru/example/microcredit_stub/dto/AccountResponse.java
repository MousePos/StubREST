package ru.example.microcredit_stub.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class AccountResponse {

    private String account;

    @JsonProperty("vip-client")
    private boolean vipClient;

    private boolean blocked;

    private String inn;

    private List<Debt> debt;

    public AccountResponse() {
    }

    public AccountResponse(
            String account,
            boolean vipClient,
            boolean blocked,
            String inn,
            List<Debt> debt
    ) {
        this.account = account;
        this.vipClient = vipClient;
        this.blocked = blocked;
        this.inn = inn;
        this.debt = debt;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public boolean isVipClient() {
        return vipClient;
    }

    public void setVipClient(boolean vipClient) {
        this.vipClient = vipClient;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public String getInn() {
        return inn;
    }

    public void setInn(String inn) {
        this.inn = inn;
    }

    public List<Debt> getDebt() {
        return debt;
    }

    public void setDebt(List<Debt> debt) {
        this.debt = debt;
    }
}