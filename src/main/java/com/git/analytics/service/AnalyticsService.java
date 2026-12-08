package com.git.analytics.service;

import com.git.analytics.client.GitHubClient;
import com.git.analytics.dto.GitHubUserResponse;
import org.springframework.stereotype.Service;
import java.util.List;
import com.git.analytics.dto.AnalyticsResponse;
import com.git.analytics.dto.GitHubRepoResponse;

@Service
public class AnalyticsService {

    private final GitHubClient gitHubClient;

    public AnalyticsService(GitHubClient gitHubClient) {
        this.gitHubClient = gitHubClient;
    }

    public GitHubUserResponse getUser(String username){
        return gitHubClient.getUser(username);
    }

    public AnalyticsResponse getAnalytics(String username){
        GitHubUserResponse gitUser = gitHubClient.getUser(username);
        List<GitHubRepoResponse> userRepos = gitHubClient.getRepositories(username);
        Map<String, Integer> languageCount = new HashMap<>();

        int sumStars = 0;
        int sumForks = 0;
        int repoCount = 0;

        //para cada repositorio na lista de user repositories, fazer tratativas. queremos contar o total de forks, o total de stars e remover os repos fork da equação.
        for (GitHubRepoResponse repo : userRepos) {
            if (repo.fork()){
                continue;
                //continua a interação dos proximos repos, break interrompe o for inteiro
            }
            sumStars += repo.stars();
            sumForks += repo.forks();
            repoCount++;

            if (repo.language() != null && !repo.language().isBlank()){
                languageCount.put(repo.language(), languageCount.getOrDefault(repo.language(), 0)+1 );
            }

        }

        AnalyticsResponse analysResponse = new AnalyticsResponse(gitUser.login(), gitUser.name(), gitUser.avatarUrl(), gitUser.followers(), gitUser.publicRepos(), repoCount, sumStars, sumForks, languageCount );
        return analysResponse;

    }
}