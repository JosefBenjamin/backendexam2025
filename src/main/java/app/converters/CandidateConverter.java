package app.converters;

import app.dtos.candidatedtos.FullCandidateDTO;
import app.dtos.candidatedtos.SimpleCandidateDTO;
import app.dtos.candidatedtos.UpdateCandidateDTO;
import app.dtos.skilldtos.SimpleSkillDTO;
import app.entities.Candidate;
import app.entities.Skill;

import java.util.HashSet;
import java.util.Set;

public class CandidateConverter {
    private static final SkillConverter skillConverter = new SkillConverter();


    public SimpleCandidateDTO toSimpleDto(Candidate entity) {
        if (entity == null) {
            return null;
        }
        return new SimpleCandidateDTO(
                entity.getFullname(),
                entity.getPhoneNumber(),
                entity.getEducationalBackground());
    }

    public Candidate toSimpleEntity(SimpleCandidateDTO dto) {
        if (dto == null) return null;
        return Candidate.builder()
                .fullname(dto.fullname())
                .phoneNumber(dto.phoneNumber())
                .educationalBackground(dto.educationalBackground())
                .build();
    }

    public FullCandidateDTO toFullDto(Candidate entity) {
        if (entity == null){
            return null;
        }

        Set<SimpleSkillDTO> skills = new HashSet<>();
        if (entity.getSkills() != null) {
            for (Skill skill : entity.getSkills()) {
                SimpleSkillDTO dto = skillConverter.toSimpleDto(skill);
                if (dto != null) {
                    skills.add(dto);
                }
            }
        }

        return new FullCandidateDTO(
                entity.getFullname(),
                entity.getPhoneNumber(),
                entity.getEducationalBackground(),
                skills);
    }


    public Candidate toFullEntity(FullCandidateDTO dto) {
        if (dto == null) {
            return null;
        }

        Set<Skill> skills = new HashSet<>();
        if (dto.simpleSkillDTOS() != null) {
            for (SimpleSkillDTO skillDTO : dto.simpleSkillDTOS()) {
                Skill skill = skillConverter.toSimpleEntity(skillDTO);
                if (skill != null) {
                    skills.add(skill);
                }
            }
        }

        Candidate candidate = Candidate.builder()
                .fullname(dto.fullname())
                .phoneNumber(dto.phoneNumber())
                .educationalBackground(dto.educationalBackground())
                .skills(new HashSet<>(skills))
                .build();

        skills.forEach(skill -> skill.getCandidates().add(candidate));
        return candidate;
    }

    public UpdateCandidateDTO toUpdateDto(Candidate entity) {
        if (entity == null) {
            return null;
        }
        return new UpdateCandidateDTO(
                entity.getId(),
                entity.getFullname(),
                entity.getPhoneNumber(),
                entity.getEducationalBackground()
        );
    }

    public Candidate toUpdateEntity(UpdateCandidateDTO dto) {
        if (dto == null) {
            return null;
        }
        return Candidate.builder()
                .id(dto.id())
                .fullname(dto.fullname())
                .phoneNumber(dto.phoneNumber())
                .educationalBackground(dto.educationalBackground())
                .build();
    }


}
