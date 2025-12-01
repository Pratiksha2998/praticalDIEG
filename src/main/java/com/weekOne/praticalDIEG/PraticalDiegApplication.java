package com.weekOne.praticalDIEG;

import com.weekOne.praticalDIEG.CakeBaker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PraticalDiegApplication implements CommandLineRunner {

    public final CakeBaker cakeBaker;
    public PraticalDiegApplication(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }

	public static void main(String[] args) {
		SpringApplication.run(PraticalDiegApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
