package app.populators;

import app.daos.SkillDAO;
import app.entities.Skill;
import app.enums.SkillCategory;

import java.util.Set;
import java.util.List;

public class SkillPopulator implements IPopulate<Skill, SkillDAO> {
    private final SkillDAO dao;

    public SkillPopulator(SkillDAO dao) {
        this.dao = dao;
    }


    /**
     * Please note the populated data has been AI generated!
     */

    @Override
    public Set<Skill> populateAndPersist(SkillDAO ignored) {
        List<Skill> skills = List.of(
                new Skill("Java", SkillCategory.PROG_LANG, "Core Java programming and OOP principles"),
                new Skill("Python", SkillCategory.PROG_LANG, "High-level scripting language for automation and data analysis"),
                new Skill("JavaScript", SkillCategory.PROG_LANG, "Dynamic programming language for web development"),
                new Skill("SQL", SkillCategory.DB, "Language for querying and managing relational databases"),
                new Skill("PostgreSQL", SkillCategory.DB, "Powerful open-source relational database system"),
                new Skill("MongoDB", SkillCategory.DB, "NoSQL document-oriented database for flexible schemas"),
                new Skill("Docker", SkillCategory.DEVOPS, "Containerization platform for packaging and deploying applications"),
                new Skill("Git", SkillCategory.DEVOPS, "Version control system for managing source code"),
                new Skill("CI/CD", SkillCategory.DEVOPS, "Continuous integration and delivery pipelines for automation"),
                new Skill("Linux", SkillCategory.DEVOPS, "Operating system and command line fundamentals for developers"),
                new Skill("HTML", SkillCategory.FRONTEND, "Markup language for structuring web pages"),
                new Skill("CSS", SkillCategory.FRONTEND, "Styling language for web layouts and responsive design"),
                new Skill("React", SkillCategory.FRONTEND, "Frontend library for building component-based user interfaces"),
                new Skill("TypeScript", SkillCategory.FRONTEND, "Typed superset of JavaScript improving reliability in large projects"),
                new Skill("Unit Testing", SkillCategory.TESTING, "Writing automated tests for individual code units"),
                new Skill("JUnit", SkillCategory.TESTING, "Java testing framework for structured unit tests"),
                new Skill("Mockito", SkillCategory.TESTING, "Mocking framework for isolating dependencies in Java tests"),
                new Skill("Selenium", SkillCategory.TESTING, "Automated UI testing framework for web applications"),
                new Skill("Data Structures", SkillCategory.DATA, "Core data organization and algorithms knowledge"),
                new Skill("SQL Optimization", SkillCategory.DATA, "Writing efficient and optimized SQL queries"),
                new Skill("Spring Boot", SkillCategory.FRAMEWORK, "Framework for rapid development of Java web applications"),
                new Skill("Javalin", SkillCategory.FRAMEWORK, "Lightweight web framework for building REST APIs in Java"),
                new Skill("Hibernate", SkillCategory.FRAMEWORK, "ORM framework for mapping Java objects to database tables"),
                new Skill("Express.js", SkillCategory.FRAMEWORK, "Node.js framework for building web servers and APIs"),
                new Skill("Flask", SkillCategory.FRAMEWORK, "Python microframework for small and fast web services")
        );

        return dao.persistList(skills);
    }


}
