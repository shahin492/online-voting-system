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
			System.out.println("--- Loading Demo Data ---");
			if (voterRepo.findByVoterId("101") == null) {
				voterRepo.save(new Voter("101", "Md. Shahin Mia"));
				System.out.println("Voter 101 added");
			}
			if (voterRepo.findByVoterId("102") == null) {
				voterRepo.save(new Voter("102", "Rafiqul Islam"));
				System.out.println("Voter 102 added");
			}
			if (voterRepo.findByVoterId("103") == null) {
				voterRepo.save(new Voter("103", "Kamal Hossain"));
				System.out.println("Voter 103 added");
			}
			
			if (candidateRepo.count() == 0) {
				candidateRepo.save(new Candidate("Candidate A"));
				candidateRepo.save(new Candidate("Candidate B"));
				candidateRepo.save(new Candidate("Candidate C"));
				System.out.println("Candidates added");
			}
			System.out.println("--- Data Loading Complete ---");
		};
	}
}
