package sandeepcsdev.gamescoreproducer.configuration;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
@Configuration
class KafkaTopicConfig {
    @Bean
    public NewTopic gameScoreTopic() {
        return TopicBuilder.name("topic-game-score").build();
    }
    @Bean
    public NewTopic topic2() {
        return TopicBuilder.name("test").build();
    }
}