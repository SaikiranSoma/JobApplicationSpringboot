package com.saikiran.SpringBootRest.service;

import com.saikiran.SpringBootRest.Model.jobPost;
import com.saikiran.SpringBootRest.Repo.jobRepo;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class JobService {



    @Autowired
    private jobRepo jobservice;

    public void addJob(jobPost jobPost){
            jobservice.save(jobPost);
    }

    public List<jobPost> getAllJobs(){

        return jobservice.findAll();
    }

    public jobPost getJob(int postId) {
        return jobservice.findById(postId).orElse(new jobPost());
    }

    public void updateJob(jobPost jobPost) {

        jobservice.save(jobPost);
    }

    public void deletejob(int postId) {
            jobservice.deleteById(postId);
    }


    public void load() {
        List<jobPost> jobs = new ArrayList<>(Arrays.asList(
                new jobPost(1, "Java Developer", "Looking for Java developer with Spring Boot skills", 1, List.of("Java", "Spring Boot", "SQL")),
                new jobPost(2, "Python Developer", "Looking for Python developer with Django experience", 2, List.of("Python", "Django", "PostgreSQL")),
                new jobPost(3, "Frontend Developer", "Looking for frontend developer with React knowledge", 1, List.of("HTML", "CSS", "JavaScript")),
                new jobPost(4, "Full Stack Developer", "Looking for full stack developer for web applications", 3, List.of("Java", "React", "MySQL")),
                new jobPost(5, "DevOps Engineer", "Looking for DevOps engineer with cloud experience", 2, List.of("AWS", "Docker", "Kubernetes")),
                new jobPost(6, "Data Analyst", "Looking for data analyst with strong SQL and Excel skills", 1, List.of("SQL", "Excel", "Power BI")),
                new jobPost(7, "Machine Learning Engineer", "Looking for ML engineer with Python and TensorFlow", 3, List.of("Python", "TensorFlow", "Pandas")),
                new jobPost(8, "Backend Developer", "Looking for backend developer with Node.js experience", 2, List.of("Node.js", "Express", "MongoDB")),
                new jobPost(9, "Android Developer", "Looking for Android developer with Kotlin skills", 2, List.of("Kotlin", "Android", "Firebase")),
                new jobPost(10, "Software Tester", "Looking for tester with automation testing knowledge", 1, List.of("Selenium", "JUnit", "TestNG"))
        ));

        jobservice.saveAll(jobs);
    }

    public List<jobPost> search(String keyword) {

        return jobservice.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
}
