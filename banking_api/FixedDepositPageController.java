package com.abhimanyu.banking_api;

import org.springframework.stereotype.Controller; // <-- Check this
import org.springframework.web.bind.annotation.GetMapping;

@Controller // <-- Make sure it's @Controller
public class FixedDepositPageController {

    @GetMapping("/fd") // <-- Check the URL
    public String showFixedDepositsPage() {
        return "fd"; // <-- Check the file name
    }
}