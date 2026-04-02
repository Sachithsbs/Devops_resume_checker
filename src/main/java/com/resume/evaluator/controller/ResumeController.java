package com.resume.evaluator.controller;

import com.resume.evaluator.model.Resume;
import com.resume.evaluator.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    @Autowired
    private ResumeService service;

    @GetMapping(value = "/ui", produces = MediaType.TEXT_HTML_VALUE)
    public String getGui() {
        return "<html><head><link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'></head>" +
               "<body class='bg-light'><div class='container mt-5'><div class='card shadow-lg p-4 mx-auto' style='max-width: 700px;'>" +
               "<h2 class='text-center mb-4'>🚀 Dynamic Resume Analyzer</h2>" +
               "<div class='row'><div class='col-md-6 mb-3'><label class='form-label font-weight-bold'>Target Role</label>" +
               "<select id='role' class='form-select'>" +
               "<option>Cybersecurity</option><option>RPA Developer</option><option>Java Developer</option>" +
               "<option>DevOps Engineer</option><option>Data Scientist</option><option>Frontend Developer</option><option>Cloud Engineer</option>" +
               "</select></div>" +
               "<div class='col-md-6 mb-3'><label class='form-label'>Candidate Name</label><input type='text' id='name' class='form-control'></div></div>" +
               "<div class='mb-3'><label class='form-label'>Upload Resume (.txt)</label><input type='file' id='fileInput' class='form-control' accept='.txt'></div>" +
               "<button onclick='process()' class='btn btn-primary w-100 fw-bold'>Run Analysis</button>" +
               "<div id='res' class='mt-4 p-4 bg-white border rounded d-none text-center'>" +
               "<h5 class='text-muted'>Score for <span id='rRole' class='text-dark fw-bold'></span></h5>" +
               "<div class='display-1 text-primary my-2' id='rScore'></div>" +
               "<div class='alert alert-info' id='rFeed'></div></div></div></div>" +
               "<script>async function process(){" +
               "const file = document.getElementById('fileInput').files[0];" +
               "const name = document.getElementById('name').value;" +
               "const role = document.getElementById('role').value;" +
               "if(!file || !name) return alert('Missing info!');" +
               "const text = await file.text();" +
               "const d = {candidateName: name, content: text};" +
               "const r = await fetch('/api/resumes/evaluate?role=' + encodeURIComponent(role),{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(d)});" +
               "const res = await r.json();" +
               "document.getElementById('res').classList.remove('d-none');" +
               "document.getElementById('rRole').innerText = role;" +
               "document.getElementById('rScore').innerText = res.score + '%';" +
               "document.getElementById('rFeed').innerText = res.feedback;}</script></body></html>";
    }

    @PostMapping("/evaluate")
    public Resume evaluate(@RequestBody Resume resume, @RequestParam String role) {
        return service.evaluateResume(resume, role);
    }
}