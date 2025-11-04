package app.services;

import app.configs.HibernateConfig;
import app.converters.CandidateConverter;
import app.converters.SkillConverter;
import app.daos.CandidateDAO;
import app.daos.SkillDAO;
import app.dtos.candidatedtos.CandidateByIdDTO;
import app.dtos.candidatedtos.FullCandidateDTO;
import app.dtos.candidatedtos.SimpleCandidateDTO;
import app.dtos.candidatedtos.UpdateCandidateDTO;
import app.dtos.skilldtos.SkillByIdDTO;
import app.entities.Candidate;
import app.entities.Skill;
import app.enums.SkillCategory;
import app.exceptions.ApiException;
import app.populators.CandidatePopulator;
import app.populators.SkillPopulator;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CandidateService {
    private final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
    private final CandidateDAO candidateDAO = CandidateDAO.getInstance(emf);
    private final SkillDAO skillDAO = SkillDAO.getInstance(emf);
    private final CandidatePopulator candidatePopulator = new CandidatePopulator(candidateDAO);
    private final SkillPopulator skillPopulator = new SkillPopulator(skillDAO);
    private final CandidateConverter candidateConverter = new CandidateConverter();

    public CandidateService(){

    }


    //TODO: Populate guides and trips to DB
    public void populateGuidesAndTrips(){
        candidatePopulator.populateAndPersist(candidateDAO);
        skillPopulator.populateAndPersist(skillDAO);
    }


    //TODO: GET /candidates returns all candidates.
    public List<FullCandidateDTO> getAllCandidates(){
        List<Candidate> candidateList = new ArrayList<>(candidateDAO.retrieveAll());
        List<FullCandidateDTO> candidateDTOList = new ArrayList<>();
        for(Candidate c : candidateList){
            candidateDTOList.add(candidateConverter.toFullDto(c));
        }
        return candidateDTOList;
    }

    //TODO: GET /candidates/{id} returns candidate details including skills.
    public FullCandidateDTO getCandidateById(CandidateByIdDTO candidateByIdDTO){
        if(candidateByIdDTO.candidateId() == null){
            throw new ApiException(404, "Must use a valid id to get the candidate");
        }
        try {
           Candidate foundCandidate = candidateDAO.findById(candidateByIdDTO.candidateId());
            return candidateConverter.toFullDto(foundCandidate);
        } catch (EntityNotFoundException ex) {
            throw new ApiException(404, "No candidate found with ID: " + candidateByIdDTO.candidateId());
        }
    }


    //TODO: POST /candidates creates a candidate.
    public SimpleCandidateDTO createCandidate(SimpleCandidateDTO simpleCandidateDTO){
        Candidate createdCandidate = candidateDAO.persist(candidateConverter.toSimpleEntity(simpleCandidateDTO));
        return candidateConverter.toSimpleDto(createdCandidate);
    }

    //TODO: PUT /candidates/{id} updates a candidate.
    public UpdateCandidateDTO updateCandidate (UpdateCandidateDTO updateCandidateDTO){
        if(updateCandidateDTO == null || updateCandidateDTO.id() == null){
            throw new ApiException(404, "The canidate you want to update, cannot be null!");
        }

        //Wrap in try-catch if time permits
        Candidate foundCandidate = candidateDAO.findById(updateCandidateDTO.id());
        if(foundCandidate == null){
            throw new ApiException(404, "Could not find a candidate to update");
        }
        foundCandidate.setFullname(updateCandidateDTO.fullname());
        foundCandidate.setPhoneNumber(updateCandidateDTO.phoneNumber());
        foundCandidate.setEducationalBackground(updateCandidateDTO.educationalBackground());

        Candidate updatedCandidate = candidateDAO.update(foundCandidate);
        return candidateConverter.toUpdateDto(updatedCandidate);
    }


    //TODO: DELETE /candidates/{id} deletes a candidate.
    public void deleteCandidate(CandidateByIdDTO candidateByIdDTO){
        if(candidateByIdDTO == null || candidateByIdDTO.candidateId() == null){
            throw new ApiException(404, "The candidate you want to delete, cannot be null!");
        }
        candidateDAO.delete(candidateByIdDTO.candidateId());
    }


    //TODO: PUT /candidates/{candidateId}/skills/{skillId} links an existing skill to a candidate.
    public FullCandidateDTO linkCandidateToSkill(CandidateByIdDTO candidateByIdDTO, SkillByIdDTO skillByIdDTO){
        if(candidateByIdDTO == null || skillByIdDTO == null){
            throw  new ApiException(404, "The ID's for the candidate or skill cannot be null!");
        }

        //Wrap in try-catch if time permits
        Candidate foundCandidate = candidateDAO.findById(candidateByIdDTO.candidateId());
        Skill foundSkill = skillDAO.findById(skillByIdDTO.skillId());
        if(foundCandidate == null){
            throw  new ApiException(404, "Could not find Candidate with ID: " + foundCandidate.getId());
        }
        if(foundSkill == null){
            throw  new ApiException(404, "Could not find Skill with ID: " + foundSkill.getId());
        }

        // Link candidate and skill using helper methods on the owning side
        foundCandidate.addSkill(foundSkill);

        // Persist the updated candidate (owning side of the relationship)
        Candidate updatedCandidate = candidateDAO.update(foundCandidate);

        // Return full candidate DTO including skills
        return candidateConverter.toFullDto(updatedCandidate);
    }


    //TODO: GET /candidates?category={category} filters candidates based on their skills’ category using JPA or streams.
    public List<FullCandidateDTO> getCandidatesByCategory(SkillCategory category)
    {
        if (category == null) {
            throw new ApiException(400, "Skill category is required");
        }

        return candidateDAO.retrieveAll().stream()
                .filter(candidate -> candidate.getSkills() != null &&
                        candidate.getSkills().stream().anyMatch(skill ->
                                category.equals(skill.getCategory())))
                .map(candidate -> candidateConverter.toFullDto(candidate)) // I didn't use :: because I find it confusing to read
                .toList();
    }


}
