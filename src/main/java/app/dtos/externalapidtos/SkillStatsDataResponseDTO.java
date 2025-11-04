package app.dtos.externalapidtos;

import java.util.List;

public record SkillStatsDataResponseDTO(
        List<ExternalSkillStatsDTO> data
) {
}
