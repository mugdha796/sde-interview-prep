package com.sdeprep.knowledgebase.controller;

import com.sdeprep.knowledgebase.entity.Problem;
import com.sdeprep.knowledgebase.service.ProblemService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {

    private final ProblemService service;


    public ProblemController(ProblemService service) {
        this.service = service;
    }

    @PostMapping
    public Problem createProblem(@RequestBody Problem problem){
        return service.saveProblem(problem);
    }

    @GetMapping
    public List<Problem> getAllProblems(){
        return service.getAllProblems();
    }

    @GetMapping("/{id}")
    public Problem getProblemById(@PathVariable Long id){
        return service.getProblemById(id).orElseThrow();
    }


}
