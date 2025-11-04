package app.controllers;

import app.dtos.candidatedtos.CandidateByIdDTO;
import app.dtos.candidatedtos.FullCandidateDTO;
import app.dtos.candidatedtos.SimpleCandidateDTO;
import app.dtos.candidatedtos.UpdateCandidateDTO;
import app.dtos.skilldtos.SkillByIdDTO;
import app.enums.SkillCategory;
import app.exceptions.ApiException;
import app.fetches.FetchSkillSlugs;
import app.services.CandidateService;
import io.javalin.http.Context;

import java.util.List;
import java.util.Map;

public class CandidateController {

    private final CandidateService candidateService;
    private final FetchSkillSlugs fetchSkillSlugs = new FetchSkillSlugs();


    public CandidateController(CandidateService candidateService){
        this.candidateService = candidateService;
    }

    //TODO: Populate guides and trips to DB
    public void populate(Context ctx){
        candidateService.populateGuidesAndTrips();
        //Because of ExceptionController we only need to send happy path status codes
        //Response
        ctx.status(201).json(Map.of("message", "Guides and trips populated"));
    }

    //TODO: GET /candidates returns all candidates.
    public void getAllCandidates(Context ctx){
        List<FullCandidateDTO> candidates = candidateService.getAllCandidates();
        ctx.status(200).json(candidates);
    }

    //TODO: GET /candidates/{id} returns candidate details including skills.
    public void getCandidateId(Context ctx) {
        Long id = ctx.pathParamAsClass("id", Long.class).get();
        FullCandidateDTO candidate = candidateService.getCandidateById(new CandidateByIdDTO(id));
        ctx.status(200).json(candidate);
    }


    //TODO: POST /candidates creates a candidate.
    public void createCandidate(Context ctx) {
            SimpleCandidateDTO request = ctx.bodyAsClass(SimpleCandidateDTO.class);
            SimpleCandidateDTO created = candidateService.createCandidate(request);
            ctx.status(201).json(created);
    }


    //TODO: PUT /candidates/{id} updates a candidate.
    public void updateCandidate(Context ctx) {
        UpdateCandidateDTO request = ctx.bodyAsClass(UpdateCandidateDTO.class);
        UpdateCandidateDTO updated = candidateService.updateCandidate(request);
        ctx.status(200).json(updated);
    }

    //TODO: DELETE /candidates/{id} deletes a candidate.
    public void deleteCandidate(Context ctx) {
        Long id = ctx.pathParamAsClass("id", Long.class).get();
        candidateService.deleteCandidate(new CandidateByIdDTO(id));
        ctx.status(204);
    }


    //TODO: PUT /candidates/{candidateId}/skills/{skillId} links an existing skill to a candidate.
    public void linkCToS(Context ctx) {
        Long candidateId = ctx.pathParamAsClass("candidateId", Long.class).get();
        Long skillId = ctx.pathParamAsClass("skillId", Long.class).get();
        FullCandidateDTO result = candidateService.linkCandidateToSkill(
                new CandidateByIdDTO(candidateId),
                new SkillByIdDTO(skillId));
        ctx.status(200).json(result);
    }

    //TODO: GET /candidates?category={category} filters candidates based on their skills’ category using JPA or streams.
    public void filterByCat(Context ctx) {
        String categoryParam = ctx.queryParam("category");
        if (categoryParam == null) {
            throw new ApiException(400, "Query parameter 'category' is required");
        }

        SkillCategory category = SkillCategory.valueOf(categoryParam.toUpperCase());
        List<FullCandidateDTO> matches = candidateService.getCandidatesByCategory(category);
        ctx.status(200).json(matches);
    }


}
