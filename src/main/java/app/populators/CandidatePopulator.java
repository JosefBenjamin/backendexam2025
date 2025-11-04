package app.populators;

import app.daos.CandidateDAO;
import app.entities.Candidate;

import java.util.Set;
import java.util.List;


public class CandidatePopulator implements IPopulate<Candidate, CandidateDAO> {
    private final CandidateDAO dao;

    public CandidatePopulator(CandidateDAO dao) {
        this.dao = dao;
    }


    /**
     * Please note the populated data has been AI generated!
     */
    @Override
    public Set<Candidate> populateAndPersist(CandidateDAO ignored) {
        List<Candidate> candidates = List.of(
                new Candidate("Emma Sørensen", " +45 20 11 22 33", "BSc Computer Science"),
                new Candidate("Lucas Nielsen", " +45 21 22 23 24", "BSc Software Engineering"),
                new Candidate("Maja Kristensen", " +45 30 40 50 60", "AP Computer Science Student"),
                new Candidate("Oliver Hansen", " +45 22 33 44 55", "Datamatiker Student"),
                new Candidate("Freja Mikkelsen", " +45 31 41 51 61", "MSc Data Science"),
                new Candidate("Noah Pedersen", " +45 42 52 62 72", "Self-taught Fullstack Developer"),
                new Candidate("Ida Johansen", " +45 23 34 45 56", "BSc Information Technology"),
                new Candidate("Villads Rasmussen", " +45 32 42 52 62", "Junior Backend Developer"),
                new Candidate("Clara Mortensen", " +45 44 55 66 77", "Frontend Development Bootcamp"),
                new Candidate("Elias Poulsen", " +45 24 35 46 57", "AP in Computer Science"),
                new Candidate("Alma Knudsen", " +45 33 43 53 63", "Cloud & DevOps Student"),
                new Candidate("Felix Lund", " +45 45 56 67 78", "MSc Software Development"),
                new Candidate("Laura Bjerre", " +45 25 36 47 58", "UX & Web Development"),
                new Candidate("Malthe Olesen", " +45 34 44 54 64", "IT Supporter background, transitioning to development"),
                new Candidate("Sofie Villumsen", " +45 26 37 48 59", "Junior QA & Test Automation")
        );

        return dao.persistList(candidates);
    }
}
