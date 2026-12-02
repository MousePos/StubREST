package ru.example.microcredit_stub.dto;

import java.util.List;

public class Contact {

    private String name;

    private List<String> telecom;

    public Contact() {
    }

    public Contact(String name, List<String> telecom) {
        this.name = name;
        this.telecom = telecom;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getTelecom() {
        return telecom;
    }

    public void setTelecom(List<String> telecom) {
        this.telecom = telecom;
    }
}