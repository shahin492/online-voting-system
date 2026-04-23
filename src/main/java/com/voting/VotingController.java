package com.voting;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class VotingController {

    @Autowired private VoterRepository voterRepo;
    @Autowired private CandidateRepository candidateRepo;

    @GetMapping("/")
    public String index() { return "index"; }

    @PostMapping("/login")
    public String login(@RequestParam String voterId, Model model) {
        Voter voter = voterRepo.findByVoterId(voterId);
        if (voter != null) {
            if (voter.isHasVoted()) {
                model.addAttribute("error", "You have already voted!");
                return "index";
            }
            model.addAttribute("voter", voter);
            model.addAttribute("candidates", candidateRepo.findAll());
            return "dashboard";
        }
        model.addAttribute("error", "Invalid Voter ID!");
        return "index";
    }

    @PostMapping("/vote")
    public String vote(@RequestParam Long voterId, @RequestParam Long candidateId, Model model) {
        Voter voter = voterRepo.findById(voterId).get();
        Candidate candidate = candidateRepo.findById(candidateId).get();

        candidate.setVoteCount(candidate.getVoteCount() + 1);
        voter.setHasVoted(true);

        candidateRepo.save(candidate);
        voterRepo.save(voter);

        model.addAttribute("msg", "Vote casted successfully for " + candidate.getName());
        return "index";
    }

    // --- এই অংশটুকু একদম শেষে যোগ করো ---
    @GetMapping("/results")
    public String viewResults(Model model) {
        model.addAttribute("candidates", candidateRepo.findAll());
        model.addAttribute("votedUsers", voterRepo.findAll().stream().filter(v -> v.isHasVoted()).toList());
        return "results";
    }
    @PostMapping("/reset")
    public String resetResults() {
        List<Candidate> candidates = candidateRepo.findAll();
        for (Candidate c : candidates) {
            c.setVoteCount(0);
        }
        candidateRepo.saveAll(candidates);

        List<Voter> voters = voterRepo.findAll();
        for (Voter v : voters) {
            v.setHasVoted(false);
        }
        voterRepo.saveAll(voters);

        return "redirect:/results";
    }
}