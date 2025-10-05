package com.imt.intes.joboffers.web;

import com.jobstudent.demo.services.JobOfferService;
import com.jobstudent.demo.DTOS.JobOfferDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final JobOfferService jobOfferService;

    public HomeController(JobOfferService jobOfferService) {
        this.jobOfferService = jobOfferService;
    }

    @GetMapping("/")
    public String home(Model model) {
        // Exemple : récupérer les 10 dernières offres actives
        List<JobOfferDto> offers = jobOfferService.searchJobOffer("%", 0, 10);
        model.addAttribute("offers", offers);
        return "home"; // => resources/templates/home.html
    }
}
