package gemini.com.example.demoGeminiChatBot.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import gemini.com.example.demoGeminiChatBot.Model.GeminiChatBotModel;

@Service
public class GeminiChatBotService {

    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    @Value("${gemini.api.key}")
    private String geminiApiKey;
	
    
    private final WebClient webClient;

    public GeminiChatBotService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }
    
    @Autowired
    GeminiChatBotModel geminiChatBotModel;
   
    public void geminiService(String question) {	
        try {
            String requestBody = String.format("""
                {
                  "contents": [
                    {
                      "parts": [
                        {
                          "text": "%s"
                        }
                      ]
                    }
                  ]
                }
                """, question);

            String response = webClient.post()
                    .uri(geminiApiUrl + geminiApiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            geminiChatBotModel.setMessage(response);

        } catch (Exception e) {
            System.err.println("Exception in geminiService: " + e.getMessage());
            
        }
    }
}
