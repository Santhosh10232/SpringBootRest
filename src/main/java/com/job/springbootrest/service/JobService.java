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
//        return repo.getAllJobs();
        return repo.findAll();

    }


    // method to add a jobPost
    public void addJobPost(JobPost jobPost) {
//        repo.addJobPost(jobPost);

        repo.save(jobPost);
    }


    public JobPost getJobPostsById(int id) {
//        return repo.getJobsById(id);
        return repo.findById(id).orElse(null);
    }

    public void updateJobPost(JobPost jobPost) {
        // For simplicity, we'll remove the old job post with the same ID and add the updated one.
//        repo.updateJobPost(jobPost);
        repo.save(jobPost);
    }

    public void deleteJobPost(int id) {
//        repo.deleteJobPost(id);
        repo.deleteById(id);
    }


    public void load() {
        // arrayList to store store JobPost objects
        List<JobPost> jobs = List.of(
                // Java Developer Job Post
                new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                        List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),

                // Frontend Developer Job Post
                new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React",
                        3, List.of("HTML", "CSS", "JavaScript", "React")),

                // Data Scientist Job Post
                new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                        List.of("Python", "Machine Learning", "Data Analysis")),

                // Network Engineer Job Post
                new JobPost(4, "Network Engineer",
                        "Design and implement computer networks for efficient data communication", 5,
                        List.of("Networking", "Cisco", "Routing", "Switching")),

                // Mobile App Developer Job Post
                new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android",
                        3, List.of("iOS Development", "Android Development", "Mobile App"))
        );

        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
    }
}