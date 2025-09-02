package sandeepcsdev.userscoredbupdate.configuration;
import lombok.AllArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import sandeepcsdev.userscoredbupdate.dto.GameScoreDto;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;

import java.util.HashMap;
import java.util.Map;

@Configuration
@AllArgsConstructor
class KafkaConsumerConfig {
    private final KafkaProperties kafkaProperties;


    @Bean
    public ConsumerFactory<String, GameScoreDto> consumerFactory() {
        JsonDeserializer<GameScoreDto> jsonDeserializer = new JsonDeserializer<>(GameScoreDto.class,false);
        StringDeserializer stringDeserializer = new StringDeserializer();
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProperties.getBootstrapServers());
        KafkaProperties.Consumer consumerProps = kafkaProperties.getConsumer();
        props.put(ConsumerConfig.GROUP_ID_CONFIG, consumerProps.getGroupId());
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, consumerProps.getAutoOffsetReset());
        return new DefaultKafkaConsumerFactory<>(props,stringDeserializer,jsonDeserializer);
    }
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, GameScoreDto> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, GameScoreDto> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);
        return factory;
    }
}