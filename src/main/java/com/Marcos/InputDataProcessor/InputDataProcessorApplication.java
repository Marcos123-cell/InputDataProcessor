package com.Marcos.InputDataProcessor;

import com.Marcos.InputDataProcessor.Main.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InputDataProcessorApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(InputDataProcessorApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var principal = new Principal();

        principal.gerarMain();
    }
}
