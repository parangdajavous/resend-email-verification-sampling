package com.metacoding;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class EmailService {
    private final String API_KEY = System.getenv("RESEND_API_KEY"); // ← Resend API Key
    private final OkHttpClient client = new OkHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void sendVerificationEmail(String toEmail, String authCode) throws IOException {
        String url = "https://api.resend.com/emails";

        // ✅ 이메일 내용 구성
        Map<String, Object> payload = new HashMap<>();
        payload.put("from", "인증센터 <onboarding@resend.dev>");
        payload.put("to", toEmail);
        payload.put("subject", "이메일 인증번호 안내"); // ← subject 추가 필수
        payload.put("html", "<p>당신의 인증번호는 <strong>" + authCode + "</strong> 입니다.</p>");

        // ✅ JSON 변환
        String json = objectMapper.writeValueAsString(payload);
        RequestBody body = RequestBody.create(json, MediaType.get("application/json"));

        // ✅ 요청 생성
        Request request = new Request.Builder()
                .url(url)
                .header("Authorization", "Bearer " + API_KEY)
                .post(body)
                .build();

        // ✅ 요청 실행 및 응답 처리
        try (Response response = client.newCall(request).execute()) {
            System.out.println("응답 코드: " + response.code());

            if (!response.isSuccessful()) {
                String errorBody = response.body() != null ? response.body().string() : "No response body";
                throw new IOException("이메일 전송 실패: " + errorBody);
            }

            System.out.println("✅ 이메일 전송 성공!");
        }
    }
}
