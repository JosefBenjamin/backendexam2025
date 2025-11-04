package app.dtos.candidatedtos;

import app.dtos.skilldtos.SimpleSkillDTO;

import java.util.Set;

public record FullCandidateDTO(
        String fullname,
        String phoneNumber,
        String educationalBackground,
        Set<SimpleSkillDTO> simpleSkillDTOS
) {
}
