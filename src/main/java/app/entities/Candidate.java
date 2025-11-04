package app.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor //required by hibernate
@Table(name = "candidate") // this is set by default, but still nice to have
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // lets DB autoincrement the id
    @EqualsAndHashCode.Include
    private Long id;

    private String fullname;

    private String phoneNumber;

    private String educationalBackground;

    //Owning side of the ManyToMany relationship with Skill

    @ManyToMany(fetch = FetchType.LAZY) // fetch lazy and default no cascade
    @JoinTable(
            name = "CandidateSkill", //Join table name requirement by the assignment
            joinColumns = @JoinColumn(name = "candidate_id"), // FK in CandidateSkill table to candidate
            inverseJoinColumns = @JoinColumn(name = "skill_id") // FK in CandidateSkill table to skill
    )
    @Builder.Default // initiates the hashset so it's never null
    @ToString.Exclude // avoid recursion
    private Set<Skill> skills = new HashSet<>();

    //Constructors
    public Candidate(String fullname, String phoneNumber, String educationalBackground){
        this.fullname = fullname;
        this.phoneNumber = phoneNumber;
        this.educationalBackground = educationalBackground;
    }

    public Candidate(Long id, String fullname, String phoneNumber, String educationalBackground){
        this.id = id;
        this.fullname = fullname;
        this.phoneNumber = phoneNumber;
        this.educationalBackground = educationalBackground;
    }


    //Helper methods
    public void addSkill(Skill skill){
        if(skill == null){
            return;  //might throw an IllegalArgumentException, never tried it before in the entity tho
        }
        skills.add(skill);
        skill.getCandidates().add(this);
    }

    public void removeSkill(Skill skill){
        if(skill == null){
            return; //might throw an IllegalArgumentException, never tried it before in the entity tho
        }
        skills.remove(skill);
        skill.getCandidates().remove(this);
    }




}
