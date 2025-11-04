package app.dtos.candidatedtos;

import app.dtos.externalapidtos.PopSalSkillsDTO;

import java.util.List;

public record CandidateWithPopSalSkillsDTO(
        String fullname,
        String phoneNumber,
        String educationalBackground,
        List<PopSalSkillsDTO> popSalSkillsDTOList
) {
}
