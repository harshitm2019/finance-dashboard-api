package in.finance.dashboard.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "app.admin")
public class AdminConfigProperties {

    private String name;
    private String password;
    private String email;

}
