package com.ume.petsalon.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Value("${groq.api.key}")
    private String groqApiKey;

    @Value("${groq.api.model:llama-3.1-8b-instant}")
    private String groqModel;

    private static final String GROQ_API_URL = "https://api.groq.com/openai/v1/chat/completions";

    private static final String SYSTEM_PROMPT = """
            Bạn là trợ lý AI của PetCare - cửa hàng thú cưng và dịch vụ chăm sóc thú cưng.
            Bạn hỗ trợ khách hàng về:
            - Thông tin sản phẩm thú cưng (thức ăn, phụ kiện, đồ chơi)
            - Dịch vụ chăm sóc (spa, cắt tỉa lông, tắm gội, khám sức khỏe)
            - Đặt lịch hẹn dịch vụ
            - Tư vấn chăm sóc thú cưng (chó, mèo)
            - Thông tin mua bán, nhận nuôi thú cưng
            Trả lời ngắn gọn, thân thiện, bằng tiếng Việt. Nếu câu hỏi ngoài phạm vi, hãy lịch sự từ chối và gợi ý liên hệ cửa hàng.
            """;

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    @PostMapping
    public ResponseEntity<?> chat(@RequestBody Map<String, Object> request) {
        try {
            @SuppressWarnings("unchecked")
            List<Map<String, String>> messages = (List<Map<String, String>>) request.get("messages");
            if (messages == null || messages.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Tin nhắn không được để trống"));
            }

            // Build messages with system prompt
            List<Map<String, String>> fullMessages = new ArrayList<>();
            fullMessages.add(Map.of("role", "system", "content", SYSTEM_PROMPT));

            // Only keep last 10 messages to limit token usage
            int start = Math.max(0, messages.size() - 10);
            for (int i = start; i < messages.size(); i++) {
                Map<String, String> msg = messages.get(i);
                String role = msg.get("role");
                String content = msg.get("content");
                if (content != null && !content.isBlank() &&
                        ("user".equals(role) || "assistant".equals(role))) {
                    fullMessages.add(Map.of("role", role, "content", content));
                }
            }

            String jsonBody = buildJsonBody(fullMessages);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(GROQ_API_URL))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + groqApiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .timeout(Duration.ofSeconds(30))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest,
                    HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return ResponseEntity.ok(response.body());
            } else {
                return ResponseEntity.status(response.statusCode())
                        .body(Map.of("error", "Lỗi từ AI service: " + response.statusCode()));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Không thể kết nối AI. Vui lòng thử lại sau."));
        }
    }

    private String buildJsonBody(List<Map<String, String>> messages) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"model\":\"").append(escapeJson(groqModel)).append("\",");
        sb.append("\"messages\":[");
        for (int i = 0; i < messages.size(); i++) {
            if (i > 0)
                sb.append(",");
            sb.append("{\"role\":\"").append(escapeJson(messages.get(i).get("role"))).append("\",");
            sb.append("\"content\":\"").append(escapeJson(messages.get(i).get("content"))).append("\"}");
        }
        sb.append("],\"max_tokens\":1024,\"temperature\":0.7}");
        return sb.toString();
    }

    private String escapeJson(String text) {
        if (text == null)
            return "";
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
