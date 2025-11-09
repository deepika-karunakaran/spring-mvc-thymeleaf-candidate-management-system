package com.springboot.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	// Home Page
	@RequestMapping("/")
	public String home() {
		return "index"; // index.jsp
	}

	// Show Add Candidate Form (GET request)
	@GetMapping("/addCandidate")
	public String showAddCandidateForm() {
		return "addCandidate"; // addCandidate.jsp
	}

	// Process Add Candidate with Marks (POST request)
	@PostMapping("/addCandidate")
	public String addCandidate(@RequestParam("cid") int cid,
			@RequestParam("cname") String cname,
			@RequestParam("mark1") int mark1,
			@RequestParam("mark2") int mark2,
			@RequestParam("mark3") int mark3,
			@RequestParam("mark4") int mark4,
			@RequestParam("mark5") int mark5,
			Model model, HttpSession session) {

		Candidate candidate = new Candidate();
		candidate.setCid(cid);
		candidate.setCname(cname);
		candidate.setMark1(mark1);
		candidate.setMark2(mark2);
		candidate.setMark3(mark3);
		candidate.setMark4(mark4);
		candidate.setMark5(mark5);

		int total = mark1 + mark2 + mark3 + mark4 + mark5;
		double percentage = total / 5.0;

		model.addAttribute("candidate", candidate);
		model.addAttribute("total", total);
		model.addAttribute("percentage", percentage);
		session.setAttribute("candidate", candidate);

		return "candidateResult"; // candidateResult.jsp
	}

	// Common ModelAttribute example
	@ModelAttribute("course")
	public String course() {
		return "Java";
	}
}