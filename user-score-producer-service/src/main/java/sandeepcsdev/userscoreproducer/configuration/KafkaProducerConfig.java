package sandeepcsdev.gamescoreproducer.configuration;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;
import sandeepcsdev.gamescoreproducer.dto.GameScoreDto;

import java.util.HashMap;
import java.util.Map;

@Configuration
class KafkaProducerConfig {

    @Value("${leaderboard.kafka.bootstrap-servers}")
    private String bootstrapServers;
    private ConfigProperties configProperties;
    @Autowired
    public KafkaProducerConfig  (ConfigProperties configProperties1) {
     this.configProperties = configProperties1;
    }
    @Bean
    public Map<String, Object> producerConfigs() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,
                StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
                JsonSerializer.class);
        // props.put(JsonSerializer.TYPE_MAPPINGS, "gameScore:sandeep.cs.dev.gamescoreservice.dto.GameScoreDto");
        //props.put(JsonSerializer.ADD_TYPE_INFO_HEADERS,false);
        return props;
    }

    @Bean
    public ProducerFactory<String, GameScoreDto> producerFactory() {
        return new DefaultKafkaProducerFactory<>(producerConfigs());
    }

    @Bean
    public KafkaTemplate<String, GameScoreDto> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}