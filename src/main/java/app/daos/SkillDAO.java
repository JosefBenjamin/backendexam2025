package app.daos;

import app.entities.Skill;
import app.exceptions.ApiException;
import app.exceptions.DatabaseException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.TypedQuery;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SkillDAO implements ICRUD<Skill>{

    private static EntityManagerFactory emf;
    private static SkillDAO instance;


    private SkillDAO(){

    }

    //Singleton
    public static SkillDAO getInstance(EntityManagerFactory emf){
        if(null == instance){
            instance = new SkillDAO();
            SkillDAO.emf = emf;
        }
        return instance;
    }


    //CREATE
    @Override
    public Skill persist(Skill entity) {
        if (entity == null) {
            throw new EntityNotFoundException("The skill object cannot be null");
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
                throw new DatabaseException(500, "Could not persist skill entity");
            }
        }    }

    @Override
    public Set<Skill> persistList(List<Skill> skills) {
        if(skills == null || skills.isEmpty()){
            throw new IllegalArgumentException("List of skills cannot be empty or null");
        }
        try(EntityManager em = emf.createEntityManager()){
            em.getTransaction().begin();
            try{
                for(Skill s : skills){
                    em.persist(s);
                }
                em.getTransaction().commit();
                return new HashSet<>(skills);
            } catch (RuntimeException e){
                if(em.getTransaction().isActive()){
                    em.getTransaction().rollback();
                }
                throw new DatabaseException(500, "Failed to persist the list of skills");
            }
        }    }


    //READ
    @Override
    public Skill findById(Long id) {
        if(id == null){
            throw new IllegalArgumentException("You must insert a Long id for the Skill object");
        }
        try(EntityManager em = emf.createEntityManager()){
            return em.find(Skill.class, id);
        }
    }

    @Override
    public Set<Skill> retrieveAll() {
        try(EntityManager em = emf.createEntityManager()){
            TypedQuery<Skill> skills = em.createQuery("SELECT s " +
                    "FROM Skill s " +
                    "ORDER BY s.category DESC ", Skill.class);

            return new HashSet<>(skills.getResultList());
        }
    }


    //UPDATE
    @Override
    public Skill update(Skill entity) {
        if(entity == null){
            throw new EntityNotFoundException("The skill entity you want to update cannot be null");
        }
        try(EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            try {
                em.merge(entity);
                em.getTransaction().commit();
                return entity;
            } catch (RuntimeException e) {
                if (em.getTransaction().isActive()){
                    em.getTransaction().rollback();
                }
                    throw new DatabaseException(500, "Could not update the skill");
            }
        }
    }


    //DELETE
    @Override
    public boolean delete(Long id) {
        if(id == null){
            throw new IllegalArgumentException("The id for the skill you want to delete, cannot be null");
        }
        try(EntityManager em = emf.createEntityManager()){
            em.getTransaction().begin();
            Skill foundSkill = em.find(Skill.class, id);
            if(foundSkill == null){
                em.getTransaction().rollback();
                throw new EntityNotFoundException("Could not find a skill to delete");
            }
            try{
                em.remove(foundSkill);
                em.getTransaction().commit();
                return true;
            } catch(RuntimeException e){
                if(em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw new ApiException(500, "failed to delete the skill");
            }
        }
    }


}
