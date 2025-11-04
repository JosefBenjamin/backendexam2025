package app.routes;

import app.controllers.CandidateController;
import app.security.enums.Role;
import app.services.CandidateService;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class CandidateRoutes {
    private final CandidateController candidateController = new CandidateController(new CandidateService());

    public EndpointGroup getRoutes() {
        return () -> {
            path("/candidates", () -> {
                post("/populate", ctx -> candidateController.populate(ctx), Role.ANYONE);
                get(ctx -> {
                    if (ctx.queryParam("category") != null) {
                        candidateController.filterByCat(ctx);
                    } else {
                        candidateController.getAllCandidates(ctx);
                    }
                }, Role.ANYONE);
                get("/{id}", ctx ->candidateController.getCandidateId(ctx), Role.ANYONE);
                put("/{id}", ctx -> candidateController.updateCandidate(ctx), Role.ANYONE);
                delete("/{id}", ctx -> candidateController.deleteCandidate(ctx), Role.ANYONE);
                put("/{candidateId}/skills/{skillId}", ctx -> candidateController.linkCToS(ctx),Role.ANYONE);
                post(ctx -> candidateController.createCandidate(ctx), Role.ANYONE);
            });
        };
    }

}
