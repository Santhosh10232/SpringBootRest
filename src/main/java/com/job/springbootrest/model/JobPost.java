package com.job.springbootrest.model;


import java.util.List;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
@Entity
public class JobPost {


    @Id
    private int postId;
    private String postProfile;
    private String postDesc;
    private Integer reqExperience;
    private List<String> postTechStack;


    public int getPostId() {
        return postId;
    }

    public Object getPostProfile() {
        return postProfile;
    }

    public Object getPostDesc() {
        return null;
    }

    public void setPostDesc(Object postDesc) {
        this.postDesc = (String) postDesc;
    }

    public Object getReqExperience() {
        return reqExperience;
    }

    public Object getPostTechStack() {
        return postTechStack;
    }

    public void setPostProfile(Object postProfile) {
        this.postProfile = (String) postProfile;
    }


    public void setReqExperience(Object reqExperience) {
        this.reqExperience = (Integer) reqExperience;

    }

    public void setPostTechStack(Object postTechStack) {
        this.postTechStack = (List<String>) postTechStack;
    }
}