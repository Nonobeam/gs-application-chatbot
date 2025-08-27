package per.nonobeam.gsapplicationchatbot.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import per.nonobeam.gsapplicationchatbot.web.service.AIService;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

  private final AIService aiService;

  @PostMapping("/chat")
  public ResponseEntity<?> chatWithAI(@RequestParam("message") String message) {
    return ResponseEntity.ok(aiService.chatbot(message));
  }
}
