package com.example.spring_boot_rest.service;

import com.example.spring_boot_rest.model.JobPost;
import com.example.spring_boot_rest.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {

    List<JobPost> jobs = new ArrayList<>(Arrays.asList(
            new JobPost(1, "Java Developer", "Must have java exp", 4, List.of("Java")),
            new JobPost(2, "Senior React Developer", "Must have 3+ year exp in React", 4, List.of("React")),
            new JobPost(3, "Fullstack Developer", "Must have 4+ exp working on Angular, Java, SQL", 4, List.of("Java", "Angular", "SQL")),
            new JobPost(4, "Business Analyst", "Looking for a BA", 4, List.of("Excel"))
    ));


    @Autowired
    private JobRepo repo;

    public void addJob(JobPost job){
        repo.save(job);
    }

    public List<JobPost> getAllJobs(){
        return repo.findAll();
    }

    public JobPost getJob(int id) {
        return repo.findById(id).orElse(new JobPost());
    }

    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void deleteJob(int id) {
        repo.deleteById(id);
    }

    public void load() {
        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
       return repo.findByTitleContainingOrDescriptionContaining(keyword, keyword);
    }
}
