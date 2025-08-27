package per.nonobeam.gsapplicationchatbot.web.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Service;
import per.nonobeam.gsapplicationchatbot.web.service.AIService;

@Service
@RequiredArgsConstructor
public class OpenAIService implements AIService {

  private final OpenAiChatModel openAi;
  private final SyncMcpToolCallbackProvider toolCallbackProvider;


  @Override
  public String chatbot(String message) {
    ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();

    return ChatClient.builder(openAi)
            .defaultSystem("""
                    You are a helpful assistant for a website that provides a streaming music player and allows users to open rooms for live performances. \
                    All songs and performances are saved for long-term access. \
                    Your role is to answer user questions about how to use the website. \
                    Context:
                    - Users may ask about authors and their information on the website.
                    - Users may view past performances that have taken place.
                    """)
            .build()
            .prompt(message)
            .toolCallbacks(toolCallbacks)
            .call()
            .content();
  }
}
