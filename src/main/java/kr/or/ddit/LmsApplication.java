package kr.or.ddit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LmsApplication {

	public static void main(String[] args) {
		System.setProperty("maxPartCount", "200");
        System.setProperty("maxPartHeaderSize", "2048");
		SpringApplication.run(LmsApplication.class, args);
	}

}
