package com.rambabu.ai.mcpserver.service;

import com.rambabu.ai.mcpserver.domain.GitInfo;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import org.eclipse.jgit.storage.file.FileRepositoryBuilder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Service
public class GitService {

    public GitInfo gitStatus() {

        try (Repository repository = new FileRepositoryBuilder()
                .readEnvironment()
                .findGitDir()
                .build();
             Git git = new Git(repository))  {
            String branch = repository.getBranch();

            Iterable<RevCommit> commits = git.log().setMaxCount(1).call();

            RevCommit latest = commits.iterator().next();

            return GitInfo.builder()
                    .branch(branch)
                    .latestCommitId(latest.getName().substring(0, 8))
                    .latestCommitMessage(latest.getShortMessage())
                    .latestCommitAuthor(latest.getAuthorIdent().getName())
                    .latestCommitTime(
                            Instant.ofEpochSecond(latest.getCommitTime())
                                    .atZone(ZoneId.systemDefault())
                                    .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .build();

        }
        catch (Exception ex) {

            return GitInfo.builder()
                    .branch("Unknown")
                    .latestCommitId("Unknown")
                    .latestCommitMessage("Git repository unavailable")
                    .latestCommitAuthor("Unknown")
                    .latestCommitTime("Unknown")
                    .build();

        }

    }

}
