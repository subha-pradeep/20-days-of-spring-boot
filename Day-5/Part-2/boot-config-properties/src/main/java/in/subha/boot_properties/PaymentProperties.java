package in.subha.boot_properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

// The prefix inside @ConfigurationProperties must be in kebab-case: "payment-gateway".
// "paymentGateway" here stops the app at startup.
// In application.properties the same prefix can be written in other styles
// (paymentGateway.type or payment-gateway.type), but kebab-case is recommended.
// If a key is missing or misspelled, there is no error: the field stays null.
@Component
@ConfigurationProperties("payment-gateway")
public class PaymentProperties {
    private String type;
    private Integer retryCount;
    private Boolean enabled;
    private Integer timeout;

    public void setType(String type) {
        this.type = type;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public void setTimeout(Integer timeout) {
        this.timeout = timeout;
    }

    public String getType() {
        return type;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public Integer getTimeout() {
        return timeout;
    }
}
