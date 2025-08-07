package com.dinesh.bookreviewhub.controller;

import com.dinesh.bookreviewhub.model.Review;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ReviewController {

    private List<Review> reviews = new ArrayList<>();
    private int reviewIdCounter = 1;

    // ✅ Home Page Mapping
    @GetMapping("/")
    public String showHomePage() {
        return "home";  // This should map to home.html in templates
    }

    // ✅ Show all reviews
    @GetMapping("/reviews/list")
    public String showAllReviews(Model model) {
        model.addAttribute("reviews", reviews);
        return "review-list";
    }

    // ✅ Show form to add review
    @GetMapping("/reviews/add")
    public String showAddForm(Model model) {
        model.addAttribute("review", new Review());
        return "add-review";
    }

    // ✅ Process form submission
    @PostMapping("/reviews/add")
    public String addReview(@ModelAttribute Review review) {
        review.setId(reviewIdCounter++);
        reviews.add(review);
        return "redirect:/reviews/list"; // ✅ corrected path
    }
}
