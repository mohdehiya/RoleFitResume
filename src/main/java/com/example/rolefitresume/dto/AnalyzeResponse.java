package com.rolefitresume.dto;

import java.util.List;

public class AnalyzeResponse {
    private List<MatchedSkill> matches;
    public AnalyzeResponse() {}
    public AnalyzeResponse(List<MatchedSkill> matches) { this.matches = matches; }
    public List<MatchedSkill> getMatches() { return matches; }
    public void setMatches(List<MatchedSkill> matches) { this.matches = matches; }
}
