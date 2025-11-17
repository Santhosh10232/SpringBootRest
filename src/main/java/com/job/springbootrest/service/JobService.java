package com.job.springbootrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.springbootrest.model.JobPost;
import com.job.springbootrest.repo.JobRepo;


@Service
public class JobService {
    @Autowired
    public JobRepo repo;



    //method to return all JobPosts
    public List<JobPost> getAllJobs() {
        return repo.getAllJobs();


    }


    // method to add a jobPost
    public void addJobPost(JobPost jobPost) {
        repo.addJobPost(jobPost);

    }


    public JobPost getJobPostsById(int id) {
        return repo.getJobsById(id);
    }

    public void updateJobPost(JobPost jobPost) {
        // For simplicity, we'll remove the old job post with the same ID and add the updated one.
        repo.updateJobPost(jobPost);
    }

    public void deleteJobPost(int id) {
        repo.deleteJobPost(id);
    }
}