package com.rolefitresume.controller;

import com.rolefitresume.dto.AnalyzeRequest;
import com.rolefitresume.dto.AnalyzeResponse;
import com.rolefitresume.service.SkillService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // allows React frontend to call this in development
public class AnalyzeController {

    private final SkillService skillService;

    public AnalyzeController(SkillService skillService) {
        this.skillService = skillService;
    }

    @PostMapping("/analyze")
    public AnalyzeResponse analyze(@RequestBody AnalyzeRequest request) {
        return new AnalyzeResponse(skillService.analyzeText(request.getJobDescription()));
    }
}
