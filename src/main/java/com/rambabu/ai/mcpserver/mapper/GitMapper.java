package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.GitInfo;
import com.rambabu.ai.mcpserver.dto.GitStatus;
import org.springframework.stereotype.Component;

@Component
public class GitMapper {

    public GitStatus toGitStatus(GitInfo gitInfo) {

        return new GitStatus(
                gitInfo.branch(),
                gitInfo.latestCommitId(),
                gitInfo.latestCommitMessage(),
                gitInfo.latestCommitAuthor(),
                gitInfo.latestCommitTime());

    }

}