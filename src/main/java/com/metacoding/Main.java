package com.metacoding;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        try {
            String email = "nuit0535@gmail.com";

            // 🔹 인증번호 생성
            String authCode = CodeUtil.generateAuthCode();
            System.out.println("생성된 인증번호: " + authCode);

            // 🔹 이메일 전송
            EmailService service = new EmailService();
            service.sendVerificationEmail(email, authCode);
        } catch (Exception e) {
            e.printStackTrace();  // 어떤 예외가 나는지 확인
        }
    }
}