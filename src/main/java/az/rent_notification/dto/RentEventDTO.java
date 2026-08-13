package az.rent_notification.dto;

import java.math.BigDecimal;

public record RentEventDTO(
        long id,
        long carId,
        long customerId,
        BigDecimal totalPrice) {
}
