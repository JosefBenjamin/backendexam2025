package app.daos;

import app.entities.Candidate;
import app.exceptions.ApiException;
import app.exceptions.DatabaseException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.TypedQuery;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CandidateDAO implements ICRUD<Candidate> {

    private static EntityManagerFactory emf;
    private static CandidateDAO instance;


    private CandidateDAO(){

    }

    //Singleton
    public static CandidateDAO getInstance(EntityManagerFactory emf){
        if(null == instance){
            instance = new CandidateDAO();
            CandidateDAO.emf = emf;
        }
        return instance;
    }


    //CREATE
    @Override
    public Candidate persist(Candidate entity) {
        if (entity == null) {
            throw new EntityNotFoundException("The Candidate object cannot be null");
        }
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            try {
                em.persist(entity);
                em.getTransaction().commit();
                return entity;
            } catch (RuntimeException e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw new DatabaseException(500, "Could not persist Candidate entity");
            }
        }    }

    @Override
    public Set<Candidate> persistList(List<Candidate> candidates) {
        if(candidates == null || candidates.isEmpty()){
            throw new IllegalArgumentException("List of candidates cannot be empty or null");
        }
        try(EntityManager em = emf.createEntityManager()){
            em.getTransaction().begin();
            try{
                for(Candidate c : candidates){
                    em.persist(c);
                }
                em.getTransaction().commit();
                return new HashSet<>(candidates);
            } catch (RuntimeException e){
                if(em.getTransaction().isActive()){
                    em.getTransaction().rollback();
                }
                throw new DatabaseException(500, "Failed to persist the list of candidates");
            }
        }
    }


    //READ
     @Override
     public Candidate findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("You must insert a Long id for the Candidate object");
        }
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Candidate> query = em.createQuery("SELECT c " +
                            "FROM Candidate c " +
                            "LEFT JOIN FETCH c.skills " +
                            "WHERE c.id = :id",
            Candidate.class);
            query.setParameter("id", id);

            List<Candidate> results = query.getResultList();
            if (results.isEmpty()) {
                throw new EntityNotFoundException("Candidate not found");
            }
            return results.get(0);
        }
    }

    @Override
    public Set<Candidate> retrieveAll() {
        try(EntityManager em = emf.createEntityManager()){
            TypedQuery<Candidate> candidates = em.createQuery("SELECT DISTINCT c " +
                    "FROM Candidate c LEFT " +
                    "JOIN FETCH c.skills " +
                    "ORDER BY c.fullname DESC", Candidate.class);
            return new HashSet<>(candidates.getResultList());
        }
    }


    //UPDATE
    @Override
    public Candidate update(Candidate entity) {
        if(entity == null){
            throw new EntityNotFoundException("The candidate entity you want to update cannot be null");
        }

        try(EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            try {
                em.merge(entity);
                em.getTransaction().commit();
                return entity;
            } catch (RuntimeException e) {
                if(em.getTransaction().isActive()){
                    em.getTransaction().rollback();
                }
                throw new DatabaseException(500, "Could not update the candidate");
            }
        }
    }


    //DELETE
    @Override
    public boolean delete(Long id) {
        if(id == null){
            throw new IllegalArgumentException("The id for the candidate you want to delete, cannot be null");
        }
        try(EntityManager em = emf.createEntityManager()){
            em.getTransaction().begin();
            Candidate foundCandidate = em.find(Candidate.class, id);
            if(foundCandidate == null){
                em.getTransaction().rollback();
                throw new EntityNotFoundException("Could not find a candidate to delete");
            }
            try{
                em.remove(foundCandidate);
                em.getTransaction().commit();
                return true;
            } catch(RuntimeException e){
                if(em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw new ApiException(500, "failed to delete the candidate");
            }
        }
    }


}
