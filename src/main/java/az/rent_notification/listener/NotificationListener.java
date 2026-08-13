package az.rent_notification.listener;

import az.rent_notification.configuration.RabbitMQConfig;
import az.rent_notification.dto.RentEventDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationListener {
    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receive(RentEventDTO event) {

        log.info("İcarəyə götürüldü: rentId={}, carId={}, customerId={}, Total-price={}",
                event.id(),
                event.carId(),
                event.customerId(),
                event.totalPrice()
        );
    }
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            MessageConverter messageConverter) {

        SimpleRabbitListenerContainerFactory factory =
                new SimpleRabbitListenerContainerFactory();

        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter);

        return factory;
    }
}
