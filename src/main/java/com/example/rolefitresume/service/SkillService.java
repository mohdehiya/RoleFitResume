package com.rolefitresume.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rolefitresume.dto.MatchedSkill;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.InputStream;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class SkillService {

    private final Map<String, List<String>> skillsMap = new LinkedHashMap<>();

    @PostConstruct
    public void init() throws Exception {
        // load skills.json from resources
        ObjectMapper om = new ObjectMapper();
        InputStream is = new ClassPathResource("skills.json").getInputStream();
        Map<String, List<String>> loaded = om.readValue(is, new TypeReference<Map<String, List<String>>>() {});
        skillsMap.putAll(loaded);
    }

    /**
     * Analyze job description and return matched skills with counts and matched aliases
     */
    public List<MatchedSkill> analyzeText(String jobDescription) {
        if (jobDescription == null) jobDescription = "";
        String text = jobDescription.toLowerCase(Locale.ROOT);

        List<MatchedSkill> results = new ArrayList<>();

        for (Map.Entry<String, List<String>> e : skillsMap.entrySet()) {
            String skill = e.getKey();
            List<String> aliases = e.getValue();

            int totalCount = 0;
            Set<String> matchedAliases = new LinkedHashSet<>();

            for (String alias : aliases) {
                String normalized = alias.toLowerCase(Locale.ROOT).trim();
                // build a regex that finds whole-word/phrase matches
                String patternStr = "\\b" + Pattern.quote(normalized) + "\\b";
                Pattern p = Pattern.compile(patternStr, Pattern.CASE_INSENSITIVE);
                Matcher m = p.matcher(text);
                boolean foundThisAlias = false;
                while (m.find()) {
                    totalCount++;
                    foundThisAlias = true;
                }
                if (foundThisAlias) matchedAliases.add(alias);
            }

            if (totalCount > 0) {
                MatchedSkill ms = new MatchedSkill();
                ms.setSkill(skill);
                ms.setMatchedAliases(new ArrayList<>(matchedAliases));
                ms.setOccurrences(totalCount);
                results.add(ms);
            }
        }

        // sort by occurrences desc (most relevant first)
        results.sort(Comparator.comparingInt(MatchedSkill::getOccurrences).reversed());
        return results;
    }
}
