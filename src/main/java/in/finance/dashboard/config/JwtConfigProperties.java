package in.finance.dashboard.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "jwt")
public class JwtConfigProperties {

     private String secretKey;
     private long expirationTime;
     private String header;
     private String prefix;

}
