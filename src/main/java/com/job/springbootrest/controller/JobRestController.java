package com.job.springbootrest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.job.springbootrest.model.JobPost;
import com.job.springbootrest.service.JobService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService service;


    @GetMapping("jobPosts")
    @ResponseBody
    public List<JobPost> getAllJobs() {
        return service.getAllJobs();

    }

    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword) {
        return service.search(keyword);

    }

    @GetMapping("jobPosts/{id}")
    @ResponseBody
    public JobPost getJobPostsById(@PathVariable("id") int id) {
        return service.getJobPostsById(id);
    }

    @PostMapping("jobPost")
    public String addJobPost(@RequestBody JobPost jobPost) {
        service.addJobPost(jobPost);
        return "Job Post added successfully";
    }

    @PutMapping("jobPost")
    public String updateJobPost(@RequestBody JobPost jobPost) {
        service.updateJobPost(jobPost);
        return "Job Post updated successfully";
    }

    @DeleteMapping("jobPost/{id}")
    public String deleteJobPost(@PathVariable("id") int id) {
        service.deleteJobPost(id);
        return "Job Post deleted successfully";
    }

    @GetMapping("load")
    public String load(){
        service.load();
        return "Data loaded successfully";
    }
}