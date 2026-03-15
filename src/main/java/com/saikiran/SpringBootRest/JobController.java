package com.saikiran.SpringBootRest;


import com.saikiran.SpringBootRest.Model.jobPost;
import com.saikiran.SpringBootRest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping(path="jobPosts",produces = {"application/json"})

    public List<jobPost> getAllJobs(){
            return service.getAllJobs();
    }

    @GetMapping("jobPost/{postId}")
    public jobPost getJobPost(@PathVariable("postId") int postId){

        return service.getJob(postId);
    }

    @GetMapping("jobPosts/keyword/{keyword}")
    public List<jobPost> searchByKeyword(@PathVariable("keyword") String keyword){
            return service.search(keyword);
    }

    @PostMapping("jobPost")
    public jobPost addJob(@RequestBody jobPost jobPost){
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @PutMapping("jobPost")
    public jobPost update(@RequestBody jobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deletePost(@PathVariable int postId){
            service.deletejob(postId);
            return "Deleted";
    }

    @GetMapping("load")
    public String loaddata(){
        service.load();
        return "Success";
    }
}
