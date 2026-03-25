package hu.szte.common_service.dto;

import hu.szte.common_service.enums.SeatType;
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
public class SeatDto {
    private UUID id;
    private String number;
    private BigDecimal cost;
    private SeatType seatType;
}