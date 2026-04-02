package com.resume.evaluator.service;

import com.resume.evaluator.model.Resume;
import com.resume.evaluator.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository repository;

    private static final Map<String, List<String>> ROLE_LIBRARY = new HashMap<>();

    static {
        ROLE_LIBRARY.put("Cybersecurity", Arrays.asList("Penetration Testing", "Metasploit", "Nmap", "Wireshark", "OSINT", "Network Security", "Linux", "Ethical Hacking", "Firewall"));
        ROLE_LIBRARY.put("RPA Developer", Arrays.asList("UiPath", "Automation Anywhere", "Bot", "Python", "Workflows", "OCR", "Blue Prism", "Excel Automation"));
        ROLE_LIBRARY.put("Java Developer", Arrays.asList("Java", "Spring Boot", "Maven", "Hibernate", "REST API", "Microservices", "Junit", "SQL"));
        ROLE_LIBRARY.put("DevOps Engineer", Arrays.asList("Docker", "Kubernetes", "Jenkins", "CI/CD", "Terraform", "Ansible", "AWS", "Azure", "Git"));
        ROLE_LIBRARY.put("Data Scientist", Arrays.asList("Python", "R", "Machine Learning", "Pandas", "NumPy", "TensorFlow", "SQL", "Tableau", "Statistics"));
        ROLE_LIBRARY.put("Frontend Developer", Arrays.asList("HTML", "CSS", "JavaScript", "React", "Angular", "Vue", "TypeScript", "Bootstrap"));
        ROLE_LIBRARY.put("Cloud Engineer", Arrays.asList("AWS", "Azure", "GCP", "CloudFormation", "Lambda", "S3", "EC2", "Serverless"));
    }

    public Resume evaluateResume(Resume resume, String role) {
        // Find keywords for the selected role, or default to a general "IT Professional" set
        List<String> keywords = ROLE_LIBRARY.getOrDefault(role, Arrays.asList("Java", "Python", "SQL", "Git", "Linux", "Cloud", "Agile"));
        
        String content = resume.getContent().toLowerCase();
        double matches = 0;
        List<String> foundSkills = new ArrayList<>();

        for (String skill : keywords) {
            if (content.contains(skill.toLowerCase())) {
                matches++;
                foundSkills.add(skill);
            }
        }

        int finalScore = (int) Math.round((matches / keywords.size()) * 100);
        
        resume.setScore(finalScore);
        resume.setFeedback("Matched " + (int)matches + " skills: " + String.join(", ", foundSkills));
        return repository.save(resume);
    }
}