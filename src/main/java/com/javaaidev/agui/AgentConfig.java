package com.javaaidev.agui;

import com.agui.core.exception.AGUIException;
import com.agui.spring.ai.SpringAIAgent;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfig {

  @Bean
  public SpringAIAgent chefAgent(ChatModel chatModel) throws AGUIException {
    return SpringAIAgent.builder()
        .agentId("chef")
        .chatModel(chatModel)
        .systemMessage("You are a master chef.")
        .build();
  }
}
