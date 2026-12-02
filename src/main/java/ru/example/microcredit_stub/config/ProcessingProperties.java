
package ru.example.microcredit_stub.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.processing")
public class ProcessingProperties {

    private int deleteDelay;

    public int getDeleteDelay() {
        return deleteDelay;
    }

    public void setDeleteDelay(int deleteDelay) {
        this.deleteDelay = deleteDelay;
    }
}
