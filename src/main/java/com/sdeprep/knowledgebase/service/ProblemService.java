package com.sdeprep.knowledgebase.service;


import com.sdeprep.knowledgebase.entity.Problem;
import com.sdeprep.knowledgebase.repository.ProblemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProblemService {

    private final ProblemRepository repository;

    public ProblemService(ProblemRepository repository) {
        this.repository = repository;
    }


    public Problem saveProblem(Problem problem){
        return repository.save(problem);
    }

    public List<Problem> getAllProblems(){
        return repository.findAll();
    }

    public Optional<Problem> getProblemById(Long id){
        return repository.findById(id);
    }

    public void deleteProblem(Long id){
        repository.deleteById(id);
    }
}
