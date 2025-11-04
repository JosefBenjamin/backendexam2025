package app.dtos.externalapidtos;

import java.time.ZonedDateTime;

public record ExternalSkillStatsDTO(
        String id,
        String slug,
        String name,
        String categoryKey,
        String description,
        Integer popularityScore,
        Integer averageSalary,
        ZonedDateTime updatedAt
) {
}
