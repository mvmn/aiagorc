package x.mvmn.aiagorc;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.modelcontextprotocol.client.McpSyncClient;

@SpringBootApplication
public class AiagorcApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(AiagorcApplication.class, args);
        List<McpSyncClient> clients = context.getBean("mcpSyncClients", List.class);
        List<? extends ToolCallbackProvider> toolCallbackProviders = clients.stream()
                .map(client -> SyncMcpToolCallbackProvider.builder().addMcpClient(client).build())
                .toList();

        ChatClient chatClient = context.getBean(ChatClient.class);
        System.out.println(chatClient.prompt("Use Chrome devtools MCP to open Google.com")
                .toolCallbacks(toolCallbackProviders.toArray(new ToolCallbackProvider[toolCallbackProviders.size()]))
                .call()
                .content());
    }

}
