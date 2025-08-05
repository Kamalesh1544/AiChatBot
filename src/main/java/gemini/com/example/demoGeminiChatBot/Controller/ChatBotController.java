package gemini.com.example.demoGeminiChatBot.Controller;


import org.springframework.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import gemini.com.example.demoGeminiChatBot.Model.GeminiChatBotModel;
import gemini.com.example.demoGeminiChatBot.Service.GeminiChatBotService;

@RestController
@RequestMapping("/api/chat")
public class ChatBotController {
	
	@Autowired
	GeminiChatBotService geminiService;
	
	@Autowired
	GeminiChatBotModel geminiBotModel;
	
	 @GetMapping("/responseAnswer")
	    public String getChatReply(@RequestParam String message) {
	         geminiService.geminiService(message);
	         return geminiBotModel.getMessage();
	    }
	

}
