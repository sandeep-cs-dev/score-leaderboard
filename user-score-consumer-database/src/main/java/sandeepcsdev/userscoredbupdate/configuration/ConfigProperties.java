package sandeepcsdev.userscoredbupdate.configuration;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
@Configuration
@ConfigurationProperties(prefix = "kafka-consumer-conf")
@Getter
@Setter
@ToString
public class ConfigProperties {
    private  String bootstrapServers;
    private  String gameScoreTopic;
    private  String groupId;
    private String autoOffsetReset;
}