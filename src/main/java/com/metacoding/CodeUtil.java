package com.metacoding;

import java.security.SecureRandom;

public class CodeUtil {
    private static final SecureRandom random = new SecureRandom();
    private static final int CODE_LENGTH = 6;

    /**
     * 6자리 숫자 인증번호 생성 (ex. "583241")
     */
    public static String generateAuthCode() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(random.nextInt(10)); // 0~9
        }
        return sb.toString();
    }
}
