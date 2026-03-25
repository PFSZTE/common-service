package hu.szte.common_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlightDto {
    private UUID id;
    private String from;
    private String destination;
    private PlaneDto plane;
    private BigDecimal baseCost;
    private ZonedDateTime departTime;
    private ZonedDateTime landTime;
}