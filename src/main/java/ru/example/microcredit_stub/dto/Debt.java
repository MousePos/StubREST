package ru.example.microcredit_stub.dto;

public class Debt {

    private int sum;
    private String description;

    public Debt() {
    }

    public Debt(int sum, String description) {
        this.sum = sum;
        this.description = description;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}