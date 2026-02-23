package com.example.webapp.controller;

import com.example.webapp.model.ContactForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Welcome");
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About");
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Contact");
        model.addAttribute("contactForm", new ContactForm());
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(@ModelAttribute ContactForm contactForm, Model model) {
        model.addAttribute("title", "Contact");
        model.addAttribute("successMessage", "Thanks, " + contactForm.getName() + "! Your message has been received.");
        model.addAttribute("contactForm", new ContactForm());
        return "contact";
    }
}
