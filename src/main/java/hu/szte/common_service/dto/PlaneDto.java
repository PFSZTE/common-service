package hu.szte.common_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaneDto {
    private UUID id;
    private String name;
    private String type;
    private Integer capacity;
    private List<SeatDto> seats;
}