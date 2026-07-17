package com.rambabu.ai.mcpserver.dto;

public record GitStatus(

        String branch,

        String latestCommitId,

        String latestCommitMessage,

        String latestCommitAuthor,

        String latestCommitTime

) {
}