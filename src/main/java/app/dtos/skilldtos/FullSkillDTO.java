package app.dtos.skilldtos;

import app.dtos.candidatedtos.SimpleCandidateDTO;
import app.enums.SkillCategory;

import java.util.Set;

public record FullSkillDTO(
        String name,
        SkillCategory category,
        String description,
        Set<SimpleCandidateDTO> simpleCandidateDTOS
) {
}
