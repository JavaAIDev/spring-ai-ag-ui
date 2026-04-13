package com.javaaidev.agui;

import com.agui.server.spring.AgUiParameters;
import com.agui.server.spring.AgUiService;
import com.agui.spring.ai.SpringAIAgent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class AgentController {

  private final AgUiService agUiService;
  private final SpringAIAgent chefAgent;

  public AgentController(AgUiService agUiService, SpringAIAgent chefAgent) {
    this.agUiService = agUiService;
    this.chefAgent = chefAgent;
  }

  @PostMapping("/agents/run")
  public SseEmitter run(@RequestBody AgUiParameters params) {
    return agUiService.runAgent(chefAgent, params);
  }
}