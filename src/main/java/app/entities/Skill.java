package app.entities;

import app.enums.SkillCategory;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor //required by hibernate
@Table(name = "skill") // this is set by default, but still nice to have
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // lets DB autoincrement the id
    @EqualsAndHashCode.Include //same id, same object
    private Long id;

    private String name;

    private SkillCategory category;

    private String description;

    @ManyToMany(mappedBy = "skills", fetch = FetchType.LAZY) // fetch lazy and default no cascade
    @ToString.Exclude
    @Builder.Default
    private Set<Candidate> candidates = new HashSet<>();


    //Constructor
    public Skill(String name, SkillCategory category, String description){
        this.name = name;
        this.category = category;
        this.description = description;
    }

    //Helper methods
    public void addCandidate(Candidate candidate){
        if(candidate == null){
            return;  //might throw an IllegalArgumentException, never tried it before in the entity tho
        }
        candidates.add(candidate);
        candidate.getSkills().add(this);
    }

    public void removeCandidate(Candidate candidate){
        if(candidate == null){
            return;  //might throw an IllegalArgumentException, never tried it before in the entity tho
        }
        candidates.remove(candidate);
        candidate.getSkills().remove(this);
    }




}
