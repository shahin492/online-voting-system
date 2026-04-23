package com.voting;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OnlineVotingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineVotingSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner dataLoader(VoterRepository voterRepo, CandidateRepository candidateRepo) {
		return args -> {
			if (voterRepo.count() == 0) {
				voterRepo.save(new Voter("101", "Md. Shahin Mia"));
				voterRepo.save(new Voter("102", "Rafiqul Islam"));
				voterRepo.save(new Voter("103", "Kamal Hossain"));
			}
			if (candidateRepo.count() == 0) {
				candidateRepo.save(new Candidate("Candidate A"));
				candidateRepo.save(new Candidate("Candidate B"));
				candidateRepo.save(new Candidate("Candidate C"));
			}
		};
	}
}
