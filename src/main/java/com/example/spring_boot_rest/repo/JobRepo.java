package com.example.spring_boot_rest.repo;

import com.example.spring_boot_rest.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

    public List<JobPost> findByTitleContainingOrDescriptionContaining(String title, String description);


//    public List<JobPost> getAllJobs(){
//        return jobs;
//    }
//
//    public void addJob(JobPost job){
//        jobs.add(job);
//        System.out.println(jobs);
//    }
//
//    public JobPost getJob(int id) {
//
//        for(JobPost job:jobs){
//            if(job.getId()==id){
//                return job;
//            }
//        }
//        return null;
//    }
//
//    public void updateJob(JobPost jobPost) {
//        for(JobPost job : jobs){
//            if(job.getId()==jobPost.getId()){
//                job.setDescription(jobPost.getDescription());
//                job.setTitle(jobPost.getTitle());
//                job.setReqExperience(jobPost.getReqExperience());
//                job.setPostTechStack(jobPost.getPostTechStack());
//            }
//        }
//    }
//
//    public void deleteJob(int id) {
//        for(JobPost job : jobs) {
//            if(job.getId()==id) {
//                jobs.remove(job);
//            }
//        }
//    }
}
