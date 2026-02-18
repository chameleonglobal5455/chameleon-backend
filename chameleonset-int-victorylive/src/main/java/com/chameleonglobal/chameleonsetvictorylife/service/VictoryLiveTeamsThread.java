package com.chameleonglobal.chameleonsetvictorylife.service;


import com.chameleonglobal.chameleonsetvictorylife.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetvictorylife.repository.CompanyintegratorCinRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

@Slf4j
public class VictoryLiveTeamsThread extends RequestTools {

    private String url;
    private List<DefaultRecord.TeamInfo> teams;
    private String signature;
    private String name;

    public VictoryLiveTeamsThread(String name, CompanyintegratorCinRepository companyintegratorCinRepository, String url, String companyId, DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate, String signature) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.url = url;
        this.teams = new ArrayList<>();
        this.signature = signature;
        this.name = name;
    }

    private boolean hasValidCategoryAndParent(DefaultRecord.Performer performer) {
        return performer.category() != null && performer.category().parent() != null;
    }

    public void run() {
        HttpHeaders headers = null;
        try {
            ResponseEntity<DefaultRecord.PerformersResponse> responseTeamsAPI = null;
            headers = buildHttpHeader(signature);
            responseTeamsAPI = makeRequest(url, headers, DefaultRecord.PerformersResponse.class, HttpMethod.GET);

            if (responseTeamsAPI != null && responseTeamsAPI.getStatusCode().is2xxSuccessful() &&
                    responseTeamsAPI.getBody() != null &&
                    responseTeamsAPI.getBody().performers() != null &&
                    !responseTeamsAPI.getBody().performers().isEmpty()) {
                List<DefaultRecord.TeamInfo> newTeams = responseTeamsAPI.getBody().performers().stream()
                        .filter(this::hasValidCategoryAndParent)
                        .map(this::factoryTeam)
                        .toList();

                log.info("thread {} - total {} - toAdd - {}", name, responseTeamsAPI.getBody().performers().size(), newTeams.size());

                teams.addAll(newTeams);

//                responseTeamsAPI.getBody().performers().forEach(performer -> {
//                    if (performer.category() != null && performer.category().parent() != null) {
//                        if (performer.category().parent().name().equalsIgnoreCase("Soccer") ||
//                                performer.category().parent().name().equalsIgnoreCase("Softball") ||
//                                performer.category().parent().name().equalsIgnoreCase("Tennis") ||
//                                performer.category().parent().name().equalsIgnoreCase("Golf") ||
//                                performer.category().parent().name().equalsIgnoreCase("Baseball") ||
//                                performer.category().parent().name().equalsIgnoreCase("Fighting") ||
//                                performer.category().parent().name().equalsIgnoreCase("Basketball") ||
//                                performer.category().parent().name().equalsIgnoreCase("Hockey")
//                        ) {
//                            teams.add(factoryTeam(performer));
//                        }
//                    }
//                });

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<DefaultRecord.TeamInfo> call() throws Exception {
        run();
        if (teams != null && !teams.isEmpty()) {
            return teams;
        }
        return null;
    }

    public DefaultRecord.TeamInfo factoryTeam(DefaultRecord.Performer performer) {
        DefaultRecord.IdAndName category = null;
        DefaultRecord.IdAndName parentCategory = null;
        if (performer.category() != null) {
            category = new DefaultRecord.IdAndName(
                performer.category().id(),
                performer.category().name()
            );

            if (performer.category().parent() != null) {
                parentCategory = new DefaultRecord.IdAndName(
                        performer.category().parent().id(),
                        performer.category().parent().name()
                );
            }
        }

        return new DefaultRecord.TeamInfo(
                new DefaultRecord.IdAndName(
                        performer.id(),
                        performer.name()
                ),
                category,
                parentCategory
        );
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public List<DefaultRecord.TeamInfo> getTeams() {
        return teams;
    }

    public void setTeams(List<DefaultRecord.TeamInfo> teams) {
        this.teams = teams;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
