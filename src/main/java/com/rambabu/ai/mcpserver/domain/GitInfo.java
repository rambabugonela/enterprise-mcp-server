package com.rambabu.ai.mcpserver.domain;

import lombok.Builder;

@Builder
public record GitInfo(

        String branch,

        String latestCommitId,

        String latestCommitMessage,

        String latestCommitAuthor,

        String latestCommitTime

) {
}