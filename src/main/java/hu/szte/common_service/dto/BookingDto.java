package hu.szte.common_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {
    private UUID id;
    private FlightDto flight;
    private UserDto user;
    private BigDecimal price;
    private Boolean checkIn;
    private BigDecimal extraPrice;
}