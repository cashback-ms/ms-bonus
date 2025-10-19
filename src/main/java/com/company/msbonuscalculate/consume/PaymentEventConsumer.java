package com.company.msbonuscalculate.consume;

import com.company.common.event.TransactionEvent;
import com.company.msbonuscalculate.service.CalculateService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static lombok.AccessLevel.PRIVATE;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class PaymentEventConsumer {
    CalculateService calculateService;

    @KafkaListener(topics = "${spring.kafka.template.default-topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(TransactionEvent event) {
        log.info("PaymentEventConsumer.consume.start event: {}", event);
        calculateService.calculate(event);
        log.info("PaymentEventConsumer.consume.end event: {}", event);

    }
}
