package com.diaz.edgar.service.wallet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class InterviewWalletServiceApplication {

  public static void main(String[] args) {
    SpringApplication.run(InterviewWalletServiceApplication.class, args);
  }

}
