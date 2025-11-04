package app.converters;

import app.dtos.candidatedtos.SimpleCandidateDTO;
import app.dtos.skilldtos.FullSkillDTO;
import app.dtos.skilldtos.SimpleSkillDTO;
import app.entities.Candidate;
import app.entities.Skill;

import java.util.HashSet;
import java.util.Set;

public class SkillConverter {
    private static final CandidateConverter candidateConverter = new CandidateConverter();

    public SimpleSkillDTO toSimpleDto(Skill entity) {
        if (entity == null) {
            return null;
        }
        return new SimpleSkillDTO(
                entity.getName(),
                entity.getCategory(),
                entity.getDescription());
    }

    public Skill toSimpleEntity(SimpleSkillDTO dto) {
        if (dto == null) {
            return null;
        }
        return Skill.builder()
                .name(dto.name())
                .category(dto.category())
                .description(dto.description())
                .build();
    }

    public FullSkillDTO toFullDto(Skill entity) {
        if (entity == null) {
            return null;
        }

        Set<SimpleCandidateDTO> candidates = new HashSet<>();
        if (entity.getCandidates() != null) {
            for (Candidate candidate : entity.getCandidates()) {
                SimpleCandidateDTO dto =
                        candidateConverter.toSimpleDto(candidate);
                if (dto != null) {
                    candidates.add(dto);
                }
            }
        }

        return new FullSkillDTO(
                entity.getName(),
                entity.getCategory(),
                entity.getDescription(),
                candidates);
    }


    public Skill toFullEntity(FullSkillDTO dto) {
        if (dto == null) {
            return null;
        }

        Set<Candidate> candidates = new HashSet<>();
        if (dto.simpleCandidateDTOS() != null) {
            for (SimpleCandidateDTO candidateDTO : dto.simpleCandidateDTOS())
            {
                Candidate candidate =
                        candidateConverter.toSimpleEntity(candidateDTO);
                if (candidate != null) {
                    candidates.add(candidate);
                }
            }
        }

        Skill skill = Skill.builder()
                .name(dto.name())
                .category(dto.category())
                .description(dto.description())
                .candidates(new HashSet<>(candidates))
                .build();

        for (Candidate candidate : candidates) {
            candidate.getSkills().add(skill);
        }

        return skill;
    }


}
