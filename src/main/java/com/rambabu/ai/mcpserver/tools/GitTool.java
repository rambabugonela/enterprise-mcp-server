package com.rambabu.ai.mcpserver.tools;

import com.rambabu.ai.mcpserver.dto.GitStatus;
import com.rambabu.ai.mcpserver.mapper.GitMapper;
import com.rambabu.ai.mcpserver.service.GitService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GitTool {

    private final GitService gitService;

    private final GitMapper gitMapper;

    @Tool(description = """
            Returns the current Git repository information including
            active branch, latest commit id, latest commit message,
            commit author and commit timestamp.
            Use this tool whenever users ask about
            source code version or Git repository information.
            """)
    public GitStatus getGitStatus() {

        return gitMapper.toGitStatus(
                gitService.gitStatus());

    }

}