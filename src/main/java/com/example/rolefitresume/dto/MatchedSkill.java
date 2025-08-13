package com.rolefitresume.dto;

import java.util.List;

public class MatchedSkill {
    private String skill;
    private List<String> matchedAliases;
    private int occurrences;

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }

    public List<String> getMatchedAliases() { return matchedAliases; }
    public void setMatchedAliases(List<String> matchedAliases) { this.matchedAliases = matchedAliases; }

    public int getOccurrences() { return occurrences; }
    public void setOccurrences(int occurrences) { this.occurrences = occurrences; }
}
