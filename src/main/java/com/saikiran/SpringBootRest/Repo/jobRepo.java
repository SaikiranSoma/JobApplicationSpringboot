package com.saikiran.SpringBootRest.Repo;

import com.saikiran.SpringBootRest.Model.jobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public interface jobRepo extends JpaRepository<jobPost,Integer> {

    List<jobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

}



//
//    List<jobPost> jobs = new ArrayList<>(Arrays.asList(
//            new jobPost(1, "Java Developer", "Looking for Java developer with Spring Boot skills", 1, List.of("Java", "Spring Boot", "SQL")),
//            new jobPost(2, "Python Developer", "Looking for Python developer with Django experience", 2, List.of("Python", "Django", "PostgreSQL")),
//            new jobPost(3, "Frontend Developer", "Looking for frontend developer with React knowledge", 1, List.of("HTML", "CSS", "JavaScript")),
//            new jobPost(4, "Full Stack Developer", "Looking for full stack developer for web applications", 3, List.of("Java", "React", "MySQL")),
//            new jobPost(5, "DevOps Engineer", "Looking for DevOps engineer with cloud experience", 2, List.of("AWS", "Docker", "Kubernetes")),
//            new jobPost(6, "Data Analyst", "Looking for data analyst with strong SQL and Excel skills", 1, List.of("SQL", "Excel", "Power BI")),
//            new jobPost(7, "Machine Learning Engineer", "Looking for ML engineer with Python and TensorFlow", 3, List.of("Python", "TensorFlow", "Pandas")),
//            new jobPost(8, "Backend Developer", "Looking for backend developer with Node.js experience", 2, List.of("Node.js", "Express", "MongoDB")),
//            new jobPost(9, "Android Developer", "Looking for Android developer with Kotlin skills", 2, List.of("Kotlin", "Android", "Firebase")),
//            new jobPost(10, "Software Tester", "Looking for tester with automation testing knowledge", 1, List.of("Selenium", "JUnit", "TestNG"))
//    ));
//    public List<jobPost> getAlljobs(){
//        return jobs;
//    }
//
//    public void addJob(jobPost job){
//        jobs.add(job);
//        System.out.println(job);
//    }
//
//    public jobPost getJob(int postId) {
//
//        for(jobPost post: jobs){
//            if(post.getPostId()==postId){
//                return post;
//            }
//        }
//        return null;
//    }
//
//    public void updateJob(jobPost jobPost) {
//        for (jobPost jobPost1: jobs){
//            if(jobPost1.getPostId()==jobPost.getPostId()){
//                jobPost1.setPostProfile(jobPost.getPostProfile());
//                jobPost1.setPostDesc(jobPost.getPostDesc());
//                jobPost1.setReqExperience(jobPost.getReqExperience());
//                jobPost1.setPostTechStack(jobPost.getPostTechStack());
//            }
//        }
//    }
//
//    public void deleteJob(int postId) {
//        for(jobPost job:jobs){
//            if(job.getPostId()==postId){
//                jobs.remove(job);
//            }
//        }
//    }