package app.dtos.externalapidtos;

import app.enums.SkillCategory;

public record PopSalSkillsDTO(
        // From your internal Skill entity
                Long skillId,
                String name,
                SkillCategory category,
                Integer popularityScore,
                Integer averageSalary
) {
}
