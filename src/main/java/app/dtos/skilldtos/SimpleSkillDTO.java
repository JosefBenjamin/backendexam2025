package app.dtos.skilldtos;

import app.enums.SkillCategory;

public record SimpleSkillDTO(
        String name,
        SkillCategory category,
        String description
) {
}
